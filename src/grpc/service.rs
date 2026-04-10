//! Tonic service implementation for the `ScheduleOptimizer` gRPC service.
//!
//! ## Tokio ↔ Rayon bridge
//!
//! The gRPC runtime (tonic/tokio) is async and non-blocking. The scheduling
//! work is CPU-bound and synchronous. The bridge pattern:
//!
//! ```text
//!  Tonic handler (tokio task)
//!          │ convert proto → domain
//!          │ rayon::spawn(move || solve_faculty(ctx))
//!          │             │
//!          │             └── rayon worker (OS thread, CPU-bound)
//!          │                   └── oneshot::Sender<Response>
//!          │
//!          │ await oneshot::Receiver
//!          ▼
//!  Response forwarded to outbound gRPC stream
//! ```
//!
//! * **Unary RPC (`OptimizeSingle`)** spawns a single rayon task and awaits
//!   its `oneshot` reply.
//! * **Bidi streaming (`OptimizeSchedules`)** reads batches one by one from
//!   the inbound stream; each batch is dispatched to rayon immediately and
//!   a tiny tokio forwarder task awaits the oneshot and pushes the response
//!   into the outbound mpsc. This means **batches are solved concurrently
//!   across rayon workers** while the inbound reader never blocks.
//!
//! Each RPC call creates its own fresh `SharedState`, so the DashMap-based
//! occupancy is isolated per session — there is no contamination across
//! independent client streams.

use std::sync::Arc;

use tokio::sync::{mpsc, oneshot};
use tokio_stream::wrappers::ReceiverStream;
use tonic::{Request, Response, Status, Streaming};
use tracing::{debug, warn};

use crate::engine::convert::{conflict_to_proto, convert_and_hydrate, scheduled_to_proto};
use crate::engine::solver::solve_faculty;
use crate::engine::state::{SharedState, ThreadLocalState, WorkerContext};
use crate::grpc::proto;

use proto::schedule_optimizer_server::ScheduleOptimizer;
use proto::{FacultyBatchRequest, FacultyBatchResponse, ScheduleRequest, ScheduleResponse};

/// The tonic service struct. Holds no per-session state: each RPC creates
/// its own [`SharedState`] for full isolation between concurrent clients.
#[derive(Default)]
pub struct ScheduleOptimizerService;

impl ScheduleOptimizerService {
    pub fn new() -> Self {
        Self
    }
}

// ─────────────────────────────────────────────
// Core batch-processing function (runs on rayon)
// ─────────────────────────────────────────────

fn process_batch(shared: Arc<SharedState>, batch: FacultyBatchRequest) -> FacultyBatchResponse {
    let id_faculty = batch.id_faculty;
    let converted = convert_and_hydrate(batch, &shared);

    let local = ThreadLocalState::new(
        converted.id_faculty,
        converted.local_teachers,
        converted.student_groups,
        converted.assignments,
        converted.policy,
    );
    let ctx = WorkerContext::new(shared, local);
    let (solved, report) = solve_faculty(ctx);

    FacultyBatchResponse {
        id_faculty,
        scheduled_blocks: solved.scheduled.iter().map(scheduled_to_proto).collect(),
        unresolved_conflicts: solved.conflicts.iter().map(conflict_to_proto).collect(),
        execution_time_ms: report.elapsed.as_millis() as i64,
        collision_count: report.collision_count as i32,
        unresolved_reasons: report.unresolved_reasons,
    }
}

/// Ship a closure onto the rayon global pool, returning a `oneshot::Receiver`
/// that the caller can `.await`. This is the fundamental Tokio→Rayon bridge
/// primitive used by both RPC handlers.
fn dispatch_to_rayon<F, T>(f: F) -> oneshot::Receiver<T>
where
    F: FnOnce() -> T + Send + 'static,
    T: Send + 'static,
{
    let (tx, rx) = oneshot::channel();
    rayon::spawn(move || {
        // If the caller dropped the receiver we just discard the result.
        let _ = tx.send(f());
    });
    rx
}

// ─────────────────────────────────────────────
// Tonic service impl
// ─────────────────────────────────────────────

#[tonic::async_trait]
impl ScheduleOptimizer for ScheduleOptimizerService {
    type OptimizeSchedulesStream = ReceiverStream<Result<FacultyBatchResponse, Status>>;

    /// Bidirectional streaming: read batches concurrently, dispatch each to
    /// rayon, forward responses back as they complete (out-of-order is OK,
    /// the client correlates by `id_faculty`).
    async fn optimize_schedules(
        &self,
        request: Request<Streaming<FacultyBatchRequest>>,
    ) -> Result<Response<Self::OptimizeSchedulesStream>, Status> {
        let mut inbound = request.into_inner();

        // Fresh per-stream shared state — isolates concurrent clients.
        let shared = Arc::new(SharedState::new());

        // Outbound channel feeding the gRPC response stream.
        let (out_tx, out_rx) = mpsc::channel::<Result<FacultyBatchResponse, Status>>(32);

        tokio::spawn(async move {
            loop {
                match inbound.message().await {
                    Ok(Some(batch)) => {
                        let shared_c = Arc::clone(&shared);
                        let out_tx_c = out_tx.clone();
                        let id_faculty = batch.id_faculty;

                        // Dispatch heavy work to rayon.
                        let rx = dispatch_to_rayon(move || process_batch(shared_c, batch));

                        // A lightweight tokio task forwards the result once
                        // rayon is done. This keeps the inbound reader
                        // free to pull the next batch immediately.
                        tokio::spawn(async move {
                            match rx.await {
                                Ok(response) => {
                                    debug!(
                                        id_faculty,
                                        scheduled = response.scheduled_blocks.len(),
                                        conflicts = response.unresolved_conflicts.len(),
                                        "faculty batch solved"
                                    );
                                    let _ = out_tx_c.send(Ok(response)).await;
                                }
                                Err(_canceled) => {
                                    warn!(id_faculty, "rayon worker dropped oneshot");
                                    let _ = out_tx_c
                                        .send(Err(Status::internal(
                                            "rayon worker dropped the response channel",
                                        )))
                                        .await;
                                }
                            }
                        });
                    }
                    Ok(None) => {
                        // Client finished sending. Drop out_tx so outstanding
                        // forwarder tasks are the only remaining senders;
                        // when they all complete the receiver will close.
                        break;
                    }
                    Err(status) => {
                        let _ = out_tx.send(Err(status)).await;
                        break;
                    }
                }
            }
        });

        Ok(Response::new(ReceiverStream::new(out_rx)))
    }

    /// Unary convenience: one batch in, one response out. Used for tests
    /// and single-faculty ad-hoc runs.
    async fn optimize_single(
        &self,
        request: Request<ScheduleRequest>,
    ) -> Result<Response<ScheduleResponse>, Status> {
        let req = request.into_inner();
        let batch = req
            .batch
            .ok_or_else(|| Status::invalid_argument("missing `batch` field"))?;

        let shared = Arc::new(SharedState::new());
        let rx = dispatch_to_rayon(move || process_batch(shared, batch));
        let result = rx
            .await
            .map_err(|_| Status::internal("rayon worker dropped the response channel"))?;

        Ok(Response::new(ScheduleResponse {
            result: Some(result),
        }))
    }
}

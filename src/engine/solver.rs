//! Heuristic constructive scheduler — the per-faculty worker run on rayon.
//!
//! ## Algorithm (executed once per `WorkerContext`)
//!
//! 1. **Pinned-class ingestion.** All assignments with `locked_placement`
//!    are reserved in the shared DashMaps *before* the search starts, so
//!    they act as immovable obstacles for everyone else. This enables
//!    re-planning flows where the client carries partial schedules forward.
//! 2. **MRV ordering.** The remaining (non-pinned) queue is sorted by a
//!    derived tuple [`MrvKey`] (`#[derive(Ord)]`): tighter teachers first,
//!    higher priority first, id as deterministic tiebreaker.
//! 3. **Block splitting.** Each `CourseAssignment` is expanded into one or
//!    more blocks based on `is_splittable` / `split_hours`.
//! 4. **Slot search.** For each block, iterate `(week_day, start_minute)`
//!    tuples on a `SLOT_GRANULARITY_MIN` grid and validate all hard
//!    constraints (teacher availability, group free, max consecutive hours,
//!    proximity/travel margin).
//! 5. **Best-Fit-Decreasing room packing.** For every accepted temporal
//!    slot, candidate spaces are tried in ascending **waste** order
//!    (`capacity - group_capacity`) so that small groups do not squat in
//!    large auditoriums needed later by bigger groups.
//! 6. **Atomic reservation (lock-ordered).**
//!    - Acquire [`SpaceSlotKey`] entries in the space-occupancy DashMap
//!      **first** (lock #1), one per slot the block spans. If any slot is
//!      taken, roll back and retry.
//!    - For general teachers, then acquire [`TeacherSlotKey`] entries in the
//!      teacher-occupancy DashMap (lock #2). On collision, roll back the
//!      **space** reservation too.
//! 7. **Jittered backoff.** On any collision, sleep a uniform 1–5 ms to
//!    break symmetric livelocks with peer workers, then try the next
//!    candidate space. Every collision is counted in the [`SolveReport`]
//!    telemetry.
//! 8. **Fail-fast.** After [`MAX_RETRIES`] collisions the block is recorded
//!    as an [`UnresolvedConflict`] (with a machine-readable
//!    [`ReasonCode`]) and the solver advances to the next assignment.

use crate::engine::domain::*;
use crate::engine::state::*;
use dashmap::mapref::entry::Entry;
use rand::Rng;
use std::collections::HashMap;
use std::thread;
use std::time::{Duration, Instant};

// ─────────────────────────────────────────────
// Tunables
// ─────────────────────────────────────────────

/// Granularity of the occupancy grid, in minutes. Larger = less DashMap
/// contention but coarser fit.
pub const SLOT_GRANULARITY_MIN: u16 = 30;

/// Max collisions a single block may absorb before fail-fast.
pub const MAX_RETRIES: u32 = 5;

/// Min / max jittered backoff on collision, in milliseconds.
const JITTER_MIN_MS: u64 = 1;
const JITTER_MAX_MS: u64 = 5;

// ─────────────────────────────────────────────
// Reason codes — machine-readable diagnostics
// ─────────────────────────────────────────────

/// Category of an `UnresolvedConflict`, emitted as a short uppercase
/// identifier for downstream aggregation (e.g. Java dashboards).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum ReasonCode {
    /// No academic space had capacity ≥ group size.
    NoCapacitySpace,
    /// `day_end - day_start` was smaller than the block duration.
    DayWindowTooSmall,
    /// Space reservation kept colliding after `MAX_RETRIES`.
    SpaceCollisionMaxRetries,
    /// General-teacher reservation kept colliding after `MAX_RETRIES`.
    TeacherCollisionMaxRetries,
    /// No (day, start) satisfied all hard constraints (teacher window,
    /// group free, max consecutive, proximity).
    NoFreeSlot,
    /// A pinned class could not be installed because its authoritative
    /// slots were already taken by an earlier pin (client-side bug).
    PinnedConflict,
    /// Student group gap policy violated: the proposed placement creates
    /// a gap between consecutive classes that exceeds max_student_gap_minutes.
    StudentGapViolation,
}

impl ReasonCode {
    pub fn as_str(self) -> &'static str {
        match self {
            ReasonCode::NoCapacitySpace => "NO_CAPACITY_SPACE",
            ReasonCode::DayWindowTooSmall => "DAY_WINDOW_TOO_SMALL",
            ReasonCode::SpaceCollisionMaxRetries => "SPACE_COLLISION_MAX_RETRIES",
            ReasonCode::TeacherCollisionMaxRetries => "TEACHER_COLLISION_MAX_RETRIES",
            ReasonCode::NoFreeSlot => "NO_FREE_SLOT",
            ReasonCode::PinnedConflict => "PINNED_CONFLICT",
            ReasonCode::StudentGapViolation => "STUDENT_GAP_VIOLATION",
        }
    }
}

// ─────────────────────────────────────────────
// MRV key — derived `Ord` on a tuple of fields
// ─────────────────────────────────────────────

/// Ordering key for the Minimum-Remaining-Values heuristic.
///
/// `#[derive(Ord)]` compares fields in **declaration order**. The order is:
/// 1. `teacher_free_minutes` ascending — fewer free minutes = more
///    constrained = first.
/// 2. `neg_priority` ascending — since this stores `-priority`, higher
///    original priority comes first.
/// 3. `id_course_assignment` — deterministic tiebreaker (same input → same
///    output, regardless of HashMap iteration order).
#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord)]
pub struct MrvKey {
    pub teacher_free_minutes: u32,
    pub neg_priority: i32,
    pub id_course_assignment: i64,
}

// ─────────────────────────────────────────────
// Solve report — returned alongside ThreadLocalState
// ─────────────────────────────────────────────

/// Telemetry gathered while solving one faculty. Marshalled into the
/// `FacultyBatchResponse` proto by `grpc::service`.
#[derive(Debug, Default)]
pub struct SolveReport {
    pub elapsed: Duration,
    /// Total collisions that triggered a jitter backoff (space + teacher).
    pub collision_count: u32,
    /// Count of unresolved conflicts broken down by `ReasonCode::as_str()`.
    pub unresolved_reasons: HashMap<String, i32>,
}

impl SolveReport {
    fn record_reason(&mut self, code: ReasonCode) {
        *self
            .unresolved_reasons
            .entry(code.as_str().to_string())
            .or_insert(0) += 1;
    }
}

// ─────────────────────────────────────────────
// Worker-local tracking structures
// ─────────────────────────────────────────────

/// A placement recorded locally by one worker. Carries the building so the
/// proximity heuristic can check travel margin against it.
#[derive(Debug, Clone, Copy)]
struct LocalPlacement {
    window: TimeWindow,
    id_building: i64,
}

// ─────────────────────────────────────────────
// Entry point
// ─────────────────────────────────────────────

/// Solve one faculty's assignments. Consumes the [`WorkerContext`] and
/// returns the populated [`ThreadLocalState`] along with a [`SolveReport`]
/// carrying telemetry.
pub fn solve_faculty(ctx: WorkerContext) -> (ThreadLocalState, SolveReport) {
    let started = Instant::now();
    let WorkerContext { shared, mut local } = ctx;
    let mut report = SolveReport::default();

    // Move assignments out so we can mutate `local.scheduled` / `local.conflicts`.
    let assignments = std::mem::take(&mut local.assignments);

    // Build quick look-ups.
    let local_teacher_map: HashMap<i64, LocalTeacher> = local
        .local_teachers
        .iter()
        .cloned()
        .map(|t| (t.id, t))
        .collect();

    // ---- Worker-local occupancy trackers. ----
    let mut teacher_placements: HashMap<(i64, u8), Vec<LocalPlacement>> = HashMap::new();
    let mut group_schedule: HashMap<(i64, u8), Vec<TimeWindow>> = HashMap::new();

    // ---- 1. Partition pinned vs. free assignments. ----
    let (pinned, free): (Vec<_>, Vec<_>) = assignments
        .into_iter()
        .partition(|a| a.locked_placement.is_some());

    // ---- 2. Install pinned classes authoritatively. ----
    for assignment in pinned {
        install_pinned_assignment(
            &assignment,
            &shared,
            &mut local,
            &mut teacher_placements,
            &mut group_schedule,
            &mut report,
        );
    }

    // ---- 3. Compute MRV keys and sort the remaining queue. ----
    let mut queue: Vec<(MrvKey, CourseAssignment)> = free
        .into_iter()
        .map(|a| {
            let free_min = teacher_free_minutes(a.id_teacher, &local_teacher_map, &shared);
            let key = MrvKey {
                teacher_free_minutes: free_min,
                neg_priority: -a.priority,
                id_course_assignment: a.id,
            };
            (key, a)
        })
        .collect();
    queue.sort_by(|a, b| a.0.cmp(&b.0));

    // ---- 4. Process the queue in MRV order. ----
    for (_mrv, assignment) in queue {
        let blocks = split_into_blocks(&assignment);
        let mut placed: Vec<ScheduledBlock> = Vec::with_capacity(blocks.len());
        let mut total_attempts: u32 = 0;
        let mut failure: Option<(ReasonCode, String)> = None;

        for block_minutes in blocks {
            match place_block(
                &assignment,
                block_minutes,
                &shared,
                &local_teacher_map,
                &teacher_placements,
                &group_schedule,
                &local.policy,
                &mut report,
            ) {
                Ok((block, building, attempts)) => {
                    total_attempts += attempts;
                    let win = TimeWindow::new(block.start, block.end);
                    teacher_placements
                        .entry((assignment.id_teacher, block.week_day.0))
                        .or_default()
                        .push(LocalPlacement {
                            window: win,
                            id_building: building,
                        });
                    group_schedule
                        .entry((assignment.id_group, block.week_day.0))
                        .or_default()
                        .push(win);
                    placed.push(block);
                }
                Err(PlaceError { code, reason, attempts }) => {
                    total_attempts += attempts;
                    failure = Some((code, reason));
                    break;
                }
            }
        }

        if let Some((code, reason)) = failure {
            // Release any partial shared reservations so the freed slots
            // become available for following assignments.
            for blk in &placed {
                release_block_from_shared(&shared, assignment.id_teacher, blk);
            }
            report.record_reason(code);
            local.conflicts.push(UnresolvedConflict {
                id_course_assignment: assignment.id,
                reason,
                retry_count: total_attempts,
                reason_code: code.as_str().to_string(),
            });
        } else {
            local.scheduled.extend(placed);
        }
    }

    report.elapsed = started.elapsed();
    (local, report)
}

// ─────────────────────────────────────────────
// Pinned-class installation
// ─────────────────────────────────────────────

/// Authoritatively insert a locked assignment into shared + local state.
///
/// Uses the same `entry()` atomicity as the regular solver path so that a
/// pinned class that collides with an already-installed pin is reported as
/// a `PINNED_CONFLICT` rather than silently overwriting. This protects
/// against buggy clients that ship two pins on the same slot.
fn install_pinned_assignment(
    assignment: &CourseAssignment,
    shared: &SharedState,
    local: &mut ThreadLocalState,
    teacher_placements: &mut HashMap<(i64, u8), Vec<LocalPlacement>>,
    group_schedule: &mut HashMap<(i64, u8), Vec<TimeWindow>>,
    report: &mut SolveReport,
) {
    let lp = match assignment.locked_placement {
        Some(lp) => lp,
        None => return,
    };
    let duration = lp.end.0.saturating_sub(lp.start.0);
    if duration == 0 {
        report.record_reason(ReasonCode::PinnedConflict);
        local.conflicts.push(UnresolvedConflict {
            id_course_assignment: assignment.id,
            reason: format!("Pinned class {} has zero-duration window", assignment.id),
            retry_count: 0,
            reason_code: ReasonCode::PinnedConflict.as_str().to_string(),
        });
        return;
    }

    // Lock #1: reserve space slots.
    let space_slots = match try_reserve_space_slots(
        shared,
        lp.id_academic_space,
        assignment.id,
        lp.week_day.0,
        lp.start.0,
        duration,
    ) {
        Ok(v) => v,
        Err(()) => {
            report.record_reason(ReasonCode::PinnedConflict);
            local.conflicts.push(UnresolvedConflict {
                id_course_assignment: assignment.id,
                reason: format!(
                    "Pinned class {} colisiona en aula {} (día {}, {}→{})",
                    assignment.id, lp.id_academic_space, lp.week_day.0, lp.start.0, lp.end.0
                ),
                retry_count: 0,
                reason_code: ReasonCode::PinnedConflict.as_str().to_string(),
            });
            return;
        }
    };

    // Lock #2: reserve teacher slots if general.
    let is_general = shared.general_teachers.contains_key(&assignment.id_teacher);
    if is_general
        && try_reserve_teacher_slots(
            shared,
            assignment.id_teacher,
            assignment.id,
            lp.week_day.0,
            lp.start.0,
            duration,
        )
        .is_err()
    {
        rollback_space_slots(shared, &space_slots);
        report.record_reason(ReasonCode::PinnedConflict);
        local.conflicts.push(UnresolvedConflict {
            id_course_assignment: assignment.id,
            reason: format!(
                "Pinned class {} colisiona con docente general {}",
                assignment.id, assignment.id_teacher
            ),
            retry_count: 0,
            reason_code: ReasonCode::PinnedConflict.as_str().to_string(),
        });
        return;
    }

    // Determine building for proximity tracking.
    let id_building = shared
        .spaces
        .get(&lp.id_academic_space)
        .map(|e| e.id_building)
        .unwrap_or(0);

    let block = ScheduledBlock {
        id_course_assignment: assignment.id,
        id_academic_space: lp.id_academic_space,
        week_day: lp.week_day,
        start: lp.start,
        end: lp.end,
    };
    let win = TimeWindow::new(lp.start, lp.end);

    teacher_placements
        .entry((assignment.id_teacher, lp.week_day.0))
        .or_default()
        .push(LocalPlacement { window: win, id_building });
    group_schedule
        .entry((assignment.id_group, lp.week_day.0))
        .or_default()
        .push(win);
    local.scheduled.push(block);
}

// ─────────────────────────────────────────────
// Block splitting
// ─────────────────────────────────────────────

fn split_into_blocks(a: &CourseAssignment) -> Vec<u16> {
    let remaining = a.total_hours.saturating_sub(a.assigned_hours);
    let total_min: u16 = (remaining.min(24) as u16).saturating_mul(60);
    if total_min == 0 {
        return vec![];
    }

    if a.is_splittable && a.split_hours > 0 {
        let chunk: u16 = (a.split_hours as u16).saturating_mul(60);
        if chunk == 0 {
            return vec![total_min];
        }
        let full = total_min / chunk;
        let remainder = total_min % chunk;
        let mut out = vec![chunk; full as usize];
        if remainder > 0 {
            out.push(remainder);
        }
        out
    } else {
        vec![total_min]
    }
}

// ─────────────────────────────────────────────
// MRV input: teacher free minutes
// ─────────────────────────────────────────────

fn teacher_free_minutes(
    id_teacher: i64,
    local_map: &HashMap<i64, LocalTeacher>,
    shared: &SharedState,
) -> u32 {
    if let Some(t) = local_map.get(&id_teacher) {
        return t
            .availability
            .values()
            .flat_map(|v| v.iter())
            .map(|w| w.duration_minutes() as u32)
            .sum();
    }
    if let Some(t) = shared.general_teachers.get(&id_teacher) {
        return t
            .availability
            .values()
            .flat_map(|v| v.iter())
            .map(|w| w.duration_minutes() as u32)
            .sum();
    }
    // Unknown teacher = wildcard → schedule LAST (maximum value).
    u32::MAX
}

// ─────────────────────────────────────────────
// Per-block placement (the slot-search + atomic insert loop)
// ─────────────────────────────────────────────

struct PlaceError {
    code: ReasonCode,
    reason: String,
    attempts: u32,
}

#[allow(clippy::too_many_arguments)]
fn place_block(
    assignment: &CourseAssignment,
    block_minutes: u16,
    shared: &SharedState,
    local_teacher_map: &HashMap<i64, LocalTeacher>,
    teacher_placements: &HashMap<(i64, u8), Vec<LocalPlacement>>,
    group_schedule: &HashMap<(i64, u8), Vec<TimeWindow>>,
    policy: &FacultyPolicy,
    report: &mut SolveReport,
) -> Result<(ScheduledBlock, i64, u32), PlaceError> {
    let mut attempts: u32 = 0;
    let is_general = !local_teacher_map.contains_key(&assignment.id_teacher);
    let travel_margin = policy.travel_margin_minutes as u16;

    // ---- Best-Fit-Decreasing candidate list. ----
    //
    // Pre-filter by capacity ≥ requirement, then sort by **waste**
    // (capacity − group_capacity) ascending. Ties broken by capacity
    // ascending. This keeps big auditoriums free for big groups that show
    // up later in the MRV queue.
    let required = assignment.group_capacity;
    let mut candidate_spaces: Vec<(i64, u32, i64, u32)> = shared
        .spaces
        .iter()
        .filter(|e| e.capacity >= required)
        .map(|e| {
            let waste = e.capacity.saturating_sub(required);
            (e.id, e.capacity, e.id_building, waste)
        })
        .collect();
    candidate_spaces.sort_by(|a, b| a.3.cmp(&b.3).then(a.1.cmp(&b.1)).then(a.0.cmp(&b.0)));

    if candidate_spaces.is_empty() {
        return Err(PlaceError {
            code: ReasonCode::NoCapacitySpace,
            reason: format!(
                "Sin aulas con capacidad >= {} para curso {}",
                assignment.group_capacity, assignment.id
            ),
            attempts: 0,
        });
    }

    let day_start = policy.day_start.0;
    let day_end = policy.day_end.0;
    if day_end.saturating_sub(day_start) < block_minutes {
        return Err(PlaceError {
            code: ReasonCode::DayWindowTooSmall,
            reason: "Ventana del día menor que la duración del bloque".into(),
            attempts: 0,
        });
    }

    // Iterate candidate (week_day, start_minute) tuples.
    for week_day in 1u8..=5 {
        let mut start = day_start;
        while start + block_minutes <= day_end {
            let window = TimeWindow::new(
                MinuteOfDay(start),
                MinuteOfDay(start + block_minutes),
            );

            // ---- Hard: teacher availability window ----
            if !is_teacher_available(
                assignment.id_teacher,
                week_day,
                &window,
                local_teacher_map,
                shared,
            ) {
                start += SLOT_GRANULARITY_MIN;
                continue;
            }

            // ---- Hard: teacher not already placed (worker-local view) ----
            if let Some(placements) = teacher_placements.get(&(assignment.id_teacher, week_day)) {
                if placements.iter().any(|p| p.window.overlaps(&window)) {
                    start += SLOT_GRANULARITY_MIN;
                    continue;
                }
            }

            // ---- Hard: max consecutive hours ----
            if violates_max_consecutive(
                assignment.id_teacher,
                week_day,
                &window,
                teacher_placements,
                policy.max_consecutive_hours,
                travel_margin,
            ) {
                start += SLOT_GRANULARITY_MIN;
                continue;
            }

            // ---- Hard: group not double-booked ----
            if let Some(wins) = group_schedule.get(&(assignment.id_group, week_day)) {
                if wins.iter().any(|w| w.overlaps(&window)) {
                    start += SLOT_GRANULARITY_MIN;
                    continue;
                }
            }

            // ---- Hard: anti-gap policy for student group continuity ----
            if !satisfies_student_gap_policy(
                assignment.id_group,
                week_day,
                &window,
                group_schedule,
                policy.max_student_gap_minutes,
            ) {
                start += SLOT_GRANULARITY_MIN;
                continue;
            }

            // ---- Temporal slot accepted. Try each candidate space (best-fit order). ----
            for (space_id, _cap, id_building, _waste) in &candidate_spaces {
                // Proximity check needs the candidate building.
                if !satisfies_proximity(
                    assignment.id_teacher,
                    week_day,
                    &window,
                    *id_building,
                    teacher_placements,
                    travel_margin,
                ) {
                    continue;
                }

                // ─── Lock #1: reserve space slots atomically ───
                match try_reserve_space_slots(
                    shared,
                    *space_id,
                    assignment.id,
                    week_day,
                    start,
                    block_minutes,
                ) {
                    Ok(space_slots) => {
                        if is_general {
                            // ─── Lock #2: reserve teacher slots ───
                            match try_reserve_teacher_slots(
                                shared,
                                assignment.id_teacher,
                                assignment.id,
                                week_day,
                                start,
                                block_minutes,
                            ) {
                                Ok(_) => {
                                    return Ok((
                                        ScheduledBlock {
                                            id_course_assignment: assignment.id,
                                            id_academic_space: *space_id,
                                            week_day: WeekDay(week_day),
                                            start: MinuteOfDay(start),
                                            end: MinuteOfDay(start + block_minutes),
                                        },
                                        *id_building,
                                        attempts,
                                    ));
                                }
                                Err(()) => {
                                    // Teacher collision — rollback space then jitter.
                                    rollback_space_slots(shared, &space_slots);
                                    attempts += 1;
                                    report.collision_count += 1;
                                    if attempts >= MAX_RETRIES {
                                        return Err(PlaceError {
                                            code: ReasonCode::TeacherCollisionMaxRetries,
                                            reason: format!(
                                                "MAX_RETRIES ({}) excedido: docente general {} en colisión",
                                                MAX_RETRIES, assignment.id_teacher
                                            ),
                                            attempts,
                                        });
                                    }
                                    jitter();
                                    continue;
                                }
                            }
                        } else {
                            // Local teacher → no cross-worker lock required.
                            return Ok((
                                ScheduledBlock {
                                    id_course_assignment: assignment.id,
                                    id_academic_space: *space_id,
                                    week_day: WeekDay(week_day),
                                    start: MinuteOfDay(start),
                                    end: MinuteOfDay(start + block_minutes),
                                },
                                *id_building,
                                attempts,
                            ));
                        }
                    }
                    Err(()) => {
                        // Space collision — jitter and try the next candidate space.
                        attempts += 1;
                        report.collision_count += 1;
                        if attempts >= MAX_RETRIES {
                            return Err(PlaceError {
                                code: ReasonCode::SpaceCollisionMaxRetries,
                                reason: format!(
                                    "MAX_RETRIES ({}) excedido: aulas de capacidad >= {} en colisión",
                                    MAX_RETRIES, assignment.group_capacity
                                ),
                                attempts,
                            });
                        }
                        jitter();
                        continue;
                    }
                }
            }

            start += SLOT_GRANULARITY_MIN;
        }
    }

    Err(PlaceError {
        code: ReasonCode::NoFreeSlot,
        reason: format!(
            "Sin slot libre para curso {} (bloque de {} min)",
            assignment.id, block_minutes
        ),
        attempts,
    })
}

// ─────────────────────────────────────────────
// Atomic DashMap reservation helpers
// ─────────────────────────────────────────────

fn slot_count(duration_minutes: u16) -> u16 {
    (duration_minutes + SLOT_GRANULARITY_MIN - 1) / SLOT_GRANULARITY_MIN
}

/// Atomically insert all slot keys for a space+window. On any collision,
/// rolls back the partial insertions and returns `Err(())`.
///
/// This is the **primary** atomic primitive of the engine: `DashMap::entry`
/// holds a per-shard lock for the duration of the match, and `Entry::Vacant`
/// → `insert` is the insert-if-absent operation. By checking each slot in
/// sequence and rolling back on failure, we build an "all-or-nothing"
/// reservation on top of per-key atomicity.
fn try_reserve_space_slots(
    shared: &SharedState,
    id_space: i64,
    id_course_assignment: i64,
    week_day: u8,
    start_minute: u16,
    duration_minutes: u16,
) -> Result<Vec<SpaceSlotKey>, ()> {
    let base = start_minute / SLOT_GRANULARITY_MIN;
    let count = slot_count(duration_minutes);
    let mut reserved: Vec<SpaceSlotKey> = Vec::with_capacity(count as usize);

    for i in 0..count {
        let key = SpaceSlotKey {
            id_space,
            week_day,
            slot_idx: base + i,
        };
        match shared.space_occupancy.entry(key) {
            Entry::Occupied(_) => {
                rollback_space_slots(shared, &reserved);
                return Err(());
            }
            Entry::Vacant(v) => {
                v.insert(id_course_assignment);
                reserved.push(key);
            }
        }
    }
    Ok(reserved)
}

fn rollback_space_slots(shared: &SharedState, slots: &[SpaceSlotKey]) {
    for k in slots {
        shared.space_occupancy.remove(k);
    }
}

/// Same atomic-insert pattern for general-teacher slots.
fn try_reserve_teacher_slots(
    shared: &SharedState,
    id_teacher: i64,
    id_course_assignment: i64,
    week_day: u8,
    start_minute: u16,
    duration_minutes: u16,
) -> Result<Vec<TeacherSlotKey>, ()> {
    let base = start_minute / SLOT_GRANULARITY_MIN;
    let count = slot_count(duration_minutes);
    let mut reserved: Vec<TeacherSlotKey> = Vec::with_capacity(count as usize);

    for i in 0..count {
        let key = TeacherSlotKey {
            id_teacher,
            week_day,
            slot_idx: base + i,
        };
        match shared.teacher_occupancy.entry(key) {
            Entry::Occupied(_) => {
                for k in &reserved {
                    shared.teacher_occupancy.remove(k);
                }
                return Err(());
            }
            Entry::Vacant(v) => {
                v.insert(id_course_assignment);
                reserved.push(key);
            }
        }
    }
    Ok(reserved)
}

/// Release a block's shared reservations (called on per-assignment rollback).
fn release_block_from_shared(shared: &SharedState, id_teacher: i64, block: &ScheduledBlock) {
    let base = block.start.0 / SLOT_GRANULARITY_MIN;
    let end_idx = block.end.0 / SLOT_GRANULARITY_MIN;
    let count = end_idx.saturating_sub(base);
    for i in 0..count {
        shared.space_occupancy.remove(&SpaceSlotKey {
            id_space: block.id_academic_space,
            week_day: block.week_day.0,
            slot_idx: base + i,
        });
        // No-op for local teachers (key absent); always safe to call.
        shared.teacher_occupancy.remove(&TeacherSlotKey {
            id_teacher,
            week_day: block.week_day.0,
            slot_idx: base + i,
        });
    }
}

// ─────────────────────────────────────────────
// Hard-constraint helpers
// ─────────────────────────────────────────────

fn is_teacher_available(
    id_teacher: i64,
    week_day: u8,
    window: &TimeWindow,
    local_map: &HashMap<i64, LocalTeacher>,
    shared: &SharedState,
) -> bool {
    let day = WeekDay(week_day);
    if let Some(t) = local_map.get(&id_teacher) {
        return t
            .availability
            .get(&day)
            .map(|wins| wins.iter().any(|w| w.contains(window)))
            .unwrap_or(false);
    }
    if let Some(t) = shared.general_teachers.get(&id_teacher) {
        return t
            .availability
            .get(&day)
            .map(|wins| wins.iter().any(|w| w.contains(window)))
            .unwrap_or(false);
    }
    // Unknown teacher → wildcard, always available.
    true
}

/// Merges prior placements + candidate window (windows within `travel_margin`
/// of each other are considered part of the same "consecutive run") and
/// returns true if any run exceeds `max_hours * 60` minutes.
fn violates_max_consecutive(
    id_teacher: i64,
    week_day: u8,
    new_window: &TimeWindow,
    occupancy: &HashMap<(i64, u8), Vec<LocalPlacement>>,
    max_hours: u32,
    travel_margin: u16,
) -> bool {
    if max_hours == 0 {
        return false;
    }
    let max_min = (max_hours as u16).saturating_mul(60);

    let existing = match occupancy.get(&(id_teacher, week_day)) {
        Some(v) if !v.is_empty() => v,
        _ => return false,
    };

    let mut all: Vec<TimeWindow> = existing.iter().map(|p| p.window).collect();
    all.push(*new_window);
    all.sort_by_key(|w| w.start.0);

    let mut run_start = all[0].start.0;
    let mut run_end = all[0].end.0;
    for w in all.iter().skip(1) {
        let gap = w.start.0.saturating_sub(run_end);
        if gap <= travel_margin {
            run_end = run_end.max(w.end.0);
        } else {
            run_start = w.start.0;
            run_end = w.end.0;
        }
        if run_end.saturating_sub(run_start) > max_min {
            return true;
        }
    }
    false
}

/// If any prior placement of the same teacher is within `travel_margin` of
/// `new_window`, both rooms must share the same building (proximity rule).
fn satisfies_proximity(
    id_teacher: i64,
    week_day: u8,
    new_window: &TimeWindow,
    candidate_building: i64,
    occupancy: &HashMap<(i64, u8), Vec<LocalPlacement>>,
    travel_margin: u16,
) -> bool {
    let placements = match occupancy.get(&(id_teacher, week_day)) {
        Some(v) => v,
        None => return true,
    };
    for p in placements {
        let gap = if new_window.start.0 >= p.window.end.0 {
            new_window.start.0 - p.window.end.0
        } else if p.window.start.0 >= new_window.end.0 {
            p.window.start.0 - new_window.end.0
        } else {
            return false; // direct overlap — already rejected upstream, be defensive
        };
        if gap <= travel_margin && p.id_building != candidate_building {
            return false;
        }
    }
    true
}

/// Anti-gap policy: check if placing this assignment violates the student
/// group's gap constraint. If max_student_gap_minutes is set, any gap between
/// consecutive classes of the same group must not exceed it.
///
/// Returns true if the placement is **valid** (no gap violation), false if it violates.
fn satisfies_student_gap_policy(
    id_group: i64,
    week_day: u8,
    new_window: &TimeWindow,
    group_schedule: &HashMap<(i64, u8), Vec<TimeWindow>>,
    max_gap_minutes: u32,
) -> bool {
    // If gap policy is disabled (0 or no limit), always accept
    if max_gap_minutes == 0 {
        return true;
    }

    let existing_windows = match group_schedule.get(&(id_group, week_day)) {
        Some(v) => v,
        None => return true, // No prior placements, so no gap to check
    };

    // For each existing window on the same day/group, check gap
    for existing in existing_windows {
        // Calculate the gap between windows
        let gap = if new_window.start.0 >= existing.end.0 {
            // new_window is after existing
            new_window.start.0 - existing.end.0
        } else if existing.start.0 >= new_window.end.0 {
            // existing is after new_window
            existing.start.0 - new_window.end.0
        } else {
            // Windows overlap — already rejected as double-booking
            // (checked before this function is called), so be defensive
            return false;
        };

        // If gap exceeds policy, reject
        if gap > max_gap_minutes as u16 {
            return false;
        }
    }

    true
}

// ─────────────────────────────────────────────
// Randomized anti-livelock backoff
// ─────────────────────────────────────────────

/// Sleeps the caller a uniformly random 1–5 ms. Called after every collision
/// to ensure that two workers who lost races on the same resource do not
/// immediately re-collide ("livelock dance").
fn jitter() {
    let ms = rand::thread_rng().gen_range(JITTER_MIN_MS..=JITTER_MAX_MS);
    thread::sleep(Duration::from_millis(ms));
}

// ─────────────────────────────────────────────
// Tests
// ─────────────────────────────────────────────

#[cfg(test)]
mod tests {
    use super::*;
    use std::sync::Arc;

    fn policy(id: i64) -> FacultyPolicy {
        FacultyPolicy {
            id_faculty: id,
            max_consecutive_hours: 8,
            travel_margin_minutes: 5,
            day_start: MinuteOfDay(420),  // 07:00
            day_end: MinuteOfDay(1320),   // 22:00
            max_student_gap_minutes: 0,   // No gap policy by default in tests
        }
    }

    fn all_day_availability() -> HashMap<WeekDay, Vec<TimeWindow>> {
        let mut m = HashMap::new();
        for d in 1..=5u8 {
            m.insert(
                WeekDay(d),
                vec![TimeWindow::new(MinuteOfDay(420), MinuteOfDay(1320))],
            );
        }
        m
    }

    fn make_assignment(id: i64, id_teacher: i64, id_group: i64, capacity: u32, hours: u32) -> CourseAssignment {
        CourseAssignment {
            id,
            id_teacher,
            id_group,
            group_capacity: capacity,
            total_hours: hours,
            assigned_hours: 0,
            is_splittable: false,
            split_hours: 0,
            priority: 5,
            locked_placement: None,
        }
    }

    #[test]
    fn mrv_key_sorts_most_constrained_first() {
        let a = MrvKey { teacher_free_minutes: 300, neg_priority: -10, id_course_assignment: 1 };
        let b = MrvKey { teacher_free_minutes: 900, neg_priority: -10, id_course_assignment: 2 };
        let c = MrvKey { teacher_free_minutes: 300, neg_priority: -5,  id_course_assignment: 3 };
        let mut v = vec![b, a, c];
        v.sort();
        assert_eq!(v[0].id_course_assignment, 1);
        assert_eq!(v[1].id_course_assignment, 3);
        assert_eq!(v[2].id_course_assignment, 2);
    }

    #[test]
    fn split_into_blocks_splits_correctly() {
        let mut a = make_assignment(1, 1, 1, 30, 6);
        a.is_splittable = true;
        a.split_hours = 2;
        assert_eq!(split_into_blocks(&a), vec![120, 120, 120]);

        a.is_splittable = false;
        assert_eq!(split_into_blocks(&a), vec![360]);

        a.is_splittable = true;
        a.split_hours = 4;
        a.total_hours = 5;
        assert_eq!(split_into_blocks(&a), vec![240, 60]);
    }

    #[test]
    fn smoke_single_assignment_places_successfully() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 50, id_building: 1, id_floor: 1 });

        let local_teachers = vec![LocalTeacher { id: 100, availability: all_day_availability() }];
        let assignments = vec![make_assignment(1000, 100, 9000, 30, 2)];

        let local = ThreadLocalState::new(10, local_teachers, vec![], assignments, policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, report) = solve_faculty(ctx);

        assert_eq!(result.scheduled.len(), 1);
        assert!(result.conflicts.is_empty());
        assert_eq!(result.scheduled[0].id_academic_space, 1);
        assert_eq!(report.collision_count, 0);
        assert!(report.unresolved_reasons.is_empty());
    }

    #[test]
    fn capacity_shortfall_produces_unresolved_conflict_with_code() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 10, id_building: 1, id_floor: 1 });

        let local_teachers = vec![LocalTeacher { id: 100, availability: all_day_availability() }];
        let assignments = vec![make_assignment(1000, 100, 9000, 50, 2)];

        let local = ThreadLocalState::new(10, local_teachers, vec![], assignments, policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, report) = solve_faculty(ctx);

        assert!(result.scheduled.is_empty());
        assert_eq!(result.conflicts.len(), 1);
        assert_eq!(result.conflicts[0].reason_code, "NO_CAPACITY_SPACE");
        assert_eq!(report.unresolved_reasons.get("NO_CAPACITY_SPACE"), Some(&1));
    }

    #[test]
    fn group_double_booking_is_rejected() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 50, id_building: 1, id_floor: 1 });
        shared.upsert_space(AcademicSpace { id: 2, capacity: 50, id_building: 1, id_floor: 1 });

        let local_teachers = vec![
            LocalTeacher { id: 100, availability: all_day_availability() },
            LocalTeacher { id: 200, availability: all_day_availability() },
        ];
        let assignments = vec![
            make_assignment(1, 100, 9000, 30, 2),
            make_assignment(2, 200, 9000, 30, 2),
        ];

        let local = ThreadLocalState::new(10, local_teachers, vec![], assignments, policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, _) = solve_faculty(ctx);

        assert_eq!(result.scheduled.len(), 2);
        let a = &result.scheduled[0];
        let b = &result.scheduled[1];
        let wa = TimeWindow::new(a.start, a.end);
        let wb = TimeWindow::new(b.start, b.end);
        assert!(
            a.week_day != b.week_day || !wa.overlaps(&wb),
            "same group must not overlap"
        );
    }

    // ─────────────────────────────────────────────
    // Phase 3 tests
    // ─────────────────────────────────────────────

    #[test]
    fn best_fit_packs_small_group_into_smallest_room() {
        // Two rooms: small (30) and auditorium (500). A 25-person class
        // must land in the small room, leaving the auditorium for later.
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 500, id_building: 1, id_floor: 1 });
        shared.upsert_space(AcademicSpace { id: 2, capacity: 30,  id_building: 1, id_floor: 1 });

        let local_teachers = vec![LocalTeacher { id: 100, availability: all_day_availability() }];
        let assignments = vec![make_assignment(1, 100, 9000, 25, 2)];

        let local = ThreadLocalState::new(10, local_teachers, vec![], assignments, policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, _) = solve_faculty(ctx);

        assert_eq!(result.scheduled.len(), 1);
        assert_eq!(
            result.scheduled[0].id_academic_space, 2,
            "best-fit must prefer the smallest capacity ≥ group size"
        );
    }

    #[test]
    fn pinned_class_is_installed_authoritatively() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 50, id_building: 1, id_floor: 1 });

        let local_teachers = vec![LocalTeacher { id: 100, availability: all_day_availability() }];

        let mut pinned = make_assignment(1, 100, 9000, 30, 2);
        pinned.locked_placement = Some(LockedPlacement {
            id_academic_space: 1,
            week_day: WeekDay(2),
            start: MinuteOfDay(540),
            end: MinuteOfDay(660),
        });

        // A second, free assignment for the SAME teacher that would normally
        // be placed Monday 07:00 but must route around the pin on Tuesday.
        let free = make_assignment(2, 100, 9001, 30, 2);

        let local = ThreadLocalState::new(10, local_teachers, vec![], vec![pinned, free], policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, report) = solve_faculty(ctx);

        assert_eq!(result.scheduled.len(), 2);
        assert!(result.conflicts.is_empty());

        let pin = result.scheduled.iter().find(|b| b.id_course_assignment == 1).unwrap();
        assert_eq!(pin.week_day, WeekDay(2));
        assert_eq!(pin.start, MinuteOfDay(540));
        assert_eq!(pin.end, MinuteOfDay(660));
        assert_eq!(pin.id_academic_space, 1);
        assert_eq!(report.collision_count, 0);
    }

    #[test]
    fn pinned_classes_that_clash_produce_pinned_conflict() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 50, id_building: 1, id_floor: 1 });

        let local_teachers = vec![
            LocalTeacher { id: 100, availability: all_day_availability() },
            LocalTeacher { id: 200, availability: all_day_availability() },
        ];

        let lp = LockedPlacement {
            id_academic_space: 1,
            week_day: WeekDay(2),
            start: MinuteOfDay(540),
            end: MinuteOfDay(660),
        };
        let mut a = make_assignment(1, 100, 9000, 30, 2);
        a.locked_placement = Some(lp);
        let mut b = make_assignment(2, 200, 9001, 30, 2);
        b.locked_placement = Some(lp);

        let local = ThreadLocalState::new(10, local_teachers, vec![], vec![a, b], policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, report) = solve_faculty(ctx);

        assert_eq!(result.scheduled.len(), 1);
        assert_eq!(result.conflicts.len(), 1);
        assert_eq!(result.conflicts[0].reason_code, "PINNED_CONFLICT");
        assert_eq!(report.unresolved_reasons.get("PINNED_CONFLICT"), Some(&1));
    }

    #[test]
    fn telemetry_collects_reason_breakdown() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 10, id_building: 1, id_floor: 1 });

        let local_teachers = vec![LocalTeacher { id: 100, availability: all_day_availability() }];

        // Two assignments that both fail NO_CAPACITY_SPACE.
        let a = make_assignment(1, 100, 9000, 50, 2);
        let b = make_assignment(2, 100, 9001, 50, 2);

        let local = ThreadLocalState::new(10, local_teachers, vec![], vec![a, b], policy(10));
        let ctx = WorkerContext::new(shared, local);
        let (result, report) = solve_faculty(ctx);

        assert_eq!(result.conflicts.len(), 2);
        assert_eq!(report.unresolved_reasons.get("NO_CAPACITY_SPACE"), Some(&2));
    }

    #[test]
    fn two_faculties_racing_for_hot_space_converge() {
        // Stress-test the Tokio/Rayon contention model: two faculties that
        // each want the SAME single "Aula Magna" on the SAME Monday morning
        // must both converge (either both get placed on different days, or
        // one loses deterministically) without livelocking.
        use std::sync::Arc;

        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace { id: 1, capacity: 500, id_building: 1, id_floor: 1 });

        let mk_ctx = |id_faculty: i64, id_teacher: i64, id_group: i64| {
            let local_teachers = vec![LocalTeacher { id: id_teacher, availability: all_day_availability() }];
            let assignments = vec![make_assignment(id_teacher, id_teacher, id_group, 400, 2)];
            let local = ThreadLocalState::new(id_faculty, local_teachers, vec![], assignments, policy(id_faculty));
            WorkerContext::new(Arc::clone(&shared), local)
        };

        let ctx_a = mk_ctx(1, 100, 9000);
        let ctx_b = mk_ctx(2, 200, 9001);

        let (ra, rb) = rayon::join(|| solve_faculty(ctx_a), || solve_faculty(ctx_b));
        let (sa, _) = ra;
        let (sb, _) = rb;

        // Both faculties must have placed their single assignment (the
        // auditorium is huge, but the atomic reservation grid still gives
        // them different slots on collision).
        assert_eq!(sa.scheduled.len() + sb.scheduled.len(), 2);
        assert!(sa.conflicts.is_empty());
        assert!(sb.conflicts.is_empty());

        // If both landed on the same slot the space_occupancy map would
        // refuse and someone would record a conflict — this asserts the
        // atomic commit path actually protects the shared resource.
        if sa.scheduled[0].week_day == sb.scheduled[0].week_day {
            let wa = TimeWindow::new(sa.scheduled[0].start, sa.scheduled[0].end);
            let wb = TimeWindow::new(sb.scheduled[0].start, sb.scheduled[0].end);
            assert!(!wa.overlaps(&wb), "shared space must not be double-booked");
        }
    }
}

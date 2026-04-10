//! Shared and thread-local state for the schedule optimization engine.
//!
//! ## Concurrency model
//!
//! ```text
//!           ┌──────────────────────────────────────────┐
//!           │           SharedState (Arc)              │
//!           │  DashMap<i64, AcademicSpace>  ← lock #1  │
//!           │  DashMap<i64, GeneralTeacher> ← lock #2  │
//!           └──────────────────────────────────────────┘
//!                              │ cloned Arc per rayon thread
//!           ┌──────────────────▼──────────────────────┐
//!           │          WorkerContext (per faculty)    │
//!           │  Arc<SharedState>     (shared, cloned)  │
//!           │  ThreadLocalState     (owned)           │
//!           └──────────────────────────────────────────┘
//! ```
//!
//! ## Lock ordering (anti-deadlock rule)
//!
//! When a worker needs BOTH an `AcademicSpace` AND a `GeneralTeacher` entry,
//! it MUST acquire the `AcademicSpace` shard **first**. This total ordering
//! eliminates cyclic wait. `WorkerContext` should be the ONLY place that
//! acquires both maps together, so solver code cannot accidentally invert
//! the order.

use crate::engine::domain::{
    AcademicSpace, CourseAssignment, FacultyPolicy, GeneralTeacher, LocalTeacher,
    ScheduledBlock, StudentGroup, UnresolvedConflict,
};
use dashmap::DashMap;
use std::sync::Arc;

// ─────────────────────────────────────────────
// Atomic-reservation keys
// ─────────────────────────────────────────────

/// Key used by the space-occupancy DashMap.
///
/// Each slot is one bucket of `SLOT_GRANULARITY_MIN` minutes.
/// An inserted value is the `id_course_assignment` that owns the slot.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash)]
pub struct SpaceSlotKey {
    pub id_space: i64,
    pub week_day: u8,
    pub slot_idx: u16,
}

/// Key used by the teacher-occupancy DashMap.
///
/// Only populated for **general** teachers — single-faculty teachers are
/// tracked in the owning worker's local `HashMap` and never touch a lock.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash)]
pub struct TeacherSlotKey {
    pub id_teacher: i64,
    pub week_day: u8,
    pub slot_idx: u16,
}

// ─────────────────────────────────────────────
// Shared state — cloned as Arc into every rayon thread
// ─────────────────────────────────────────────

/// State shared across ALL faculty workers running in parallel.
///
/// Both maps are wrapped in `Arc` so they are cheaply cloned into rayon
/// worker closures. `DashMap` provides per-shard locking internally.
///
/// Access discipline:
/// - Acquire `spaces` shard before `general_teachers` shard (lock ordering).
/// - Prefer `try_get` / `entry` non-blocking operations over blocking ones.
#[derive(Debug, Clone)]
pub struct SharedState {
    /// Rooms and labs, keyed by `id_academic_space`.
    ///
    /// Populated during each `FacultyBatchRequest` (the batch carries the full
    /// space list). Spring Boot is the canonical source of truth, so the
    /// engine treats each batch as authoritative and upserts blindly.
    pub spaces: Arc<DashMap<i64, AcademicSpace>>,

    /// Teachers whose assignments span multiple faculties, keyed by `id_teacher`.
    pub general_teachers: Arc<DashMap<i64, GeneralTeacher>>,

    /// Atomic occupancy map for academic spaces. The sole purpose of this map
    /// is to enforce mutual exclusion across parallel faculty workers racing
    /// for the same room.  Value = `id_course_assignment` currently holding
    /// the slot.
    ///
    /// **Lock ordering:** always acquire a shard of this map **before**
    /// `teacher_occupancy`.
    pub space_occupancy: Arc<DashMap<SpaceSlotKey, i64>>,

    /// Atomic occupancy map for **general** teachers only. Local teachers
    /// are tracked in each worker's own `HashMap` with no synchronization.
    pub teacher_occupancy: Arc<DashMap<TeacherSlotKey, i64>>,
}

impl SharedState {
    /// Construct a new, empty shared state.
    pub fn new() -> Self {
        SharedState {
            spaces: Arc::new(DashMap::new()),
            general_teachers: Arc::new(DashMap::new()),
            space_occupancy: Arc::new(DashMap::new()),
            teacher_occupancy: Arc::new(DashMap::new()),
        }
    }

    /// Upsert an academic space. Used when hydrating from a batch payload.
    pub fn upsert_space(&self, space: AcademicSpace) {
        self.spaces.insert(space.id, space);
    }

    /// Upsert a general teacher.
    pub fn upsert_general_teacher(&self, teacher: GeneralTeacher) {
        self.general_teachers.insert(teacher.id, teacher);
    }

    /// Returns the number of spaces currently held. Useful for metrics / logging.
    pub fn space_count(&self) -> usize {
        self.spaces.len()
    }

    /// Returns the number of general teachers currently held.
    pub fn general_teacher_count(&self) -> usize {
        self.general_teachers.len()
    }
}

impl Default for SharedState {
    fn default() -> Self {
        Self::new()
    }
}

// ─────────────────────────────────────────────
// Thread-local state — owned by one faculty worker
// ─────────────────────────────────────────────

/// State that belongs exclusively to one faculty's worker thread.
///
/// Because rayon closures are `'static`-bounded, this struct is passed by
/// value into each task. No synchronization primitives are needed for the
/// fields here — this is the "zero-cost" side of the concurrency model.
#[derive(Debug)]
pub struct ThreadLocalState {
    pub id_faculty: i64,

    /// Teachers who teach only within this faculty.
    pub local_teachers: Vec<LocalTeacher>,

    /// Student groups belonging to this faculty.
    pub student_groups: Vec<StudentGroup>,

    /// The assignments this worker must schedule.
    pub assignments: Vec<CourseAssignment>,

    /// Scheduling constraints for this faculty.
    pub policy: FacultyPolicy,

    /// Blocks successfully placed so far (grows during engine run).
    pub scheduled: Vec<ScheduledBlock>,

    /// Assignments that could not be resolved (grows during engine run).
    pub conflicts: Vec<UnresolvedConflict>,
}

impl ThreadLocalState {
    /// Build an empty thread-local state for a faculty.
    pub fn new(
        id_faculty: i64,
        local_teachers: Vec<LocalTeacher>,
        student_groups: Vec<StudentGroup>,
        assignments: Vec<CourseAssignment>,
        policy: FacultyPolicy,
    ) -> Self {
        ThreadLocalState {
            id_faculty,
            local_teachers,
            student_groups,
            assignments,
            policy,
            scheduled: Vec::new(),
            conflicts: Vec::new(),
        }
    }
}

// ─────────────────────────────────────────────
// WorkerContext — what a single faculty rayon task sees
// ─────────────────────────────────────────────

/// The complete context passed to a single faculty's rayon worker.
///
/// Owns its [`ThreadLocalState`] and holds a cheap `Arc` clone of
/// [`SharedState`], so it can read and write shared rooms/general-teachers
/// while operating in its own rayon thread.
pub struct WorkerContext {
    /// Shared across all workers — `Arc` so `DashMap` is not duplicated.
    pub shared: Arc<SharedState>,

    /// Data owned exclusively by this faculty's worker.
    pub local: ThreadLocalState,
}

impl WorkerContext {
    /// Construct a worker context.
    pub fn new(shared: Arc<SharedState>, local: ThreadLocalState) -> Self {
        WorkerContext { shared, local }
    }

    /// Phase-1 stub: iterate shared spaces and return the id of the first
    /// space that satisfies a capacity requirement.
    ///
    /// Lock ordering: touches `shared.spaces` only — never `general_teachers`
    /// within this method, so the ordering constraint is trivially satisfied.
    pub fn try_find_space(&self, required_capacity: u32) -> Option<i64> {
        for entry in self.shared.spaces.iter() {
            if entry.capacity >= required_capacity {
                return Some(*entry.key());
            }
        }
        None
    }
}

// ─────────────────────────────────────────────
// Tests
// ─────────────────────────────────────────────

#[cfg(test)]
mod tests {
    use super::*;
    use crate::engine::domain::MinuteOfDay;

    fn empty_policy(id_faculty: i64) -> FacultyPolicy {
        FacultyPolicy {
            id_faculty,
            max_consecutive_hours: 4,
            travel_margin_minutes: 5,
            day_start: MinuteOfDay(420),
            day_end: MinuteOfDay(1320),
        }
    }

    #[test]
    fn shared_state_upserts_spaces() {
        let shared = SharedState::new();
        shared.upsert_space(AcademicSpace {
            id: 1,
            capacity: 30,
            id_building: 10,
            id_floor: 1,
        });
        assert_eq!(shared.space_count(), 1);
    }

    #[test]
    fn worker_context_finds_space_by_capacity() {
        let shared = Arc::new(SharedState::new());
        shared.upsert_space(AcademicSpace {
            id: 100,
            capacity: 20,
            id_building: 1,
            id_floor: 1,
        });
        shared.upsert_space(AcademicSpace {
            id: 200,
            capacity: 60,
            id_building: 1,
            id_floor: 2,
        });

        let local = ThreadLocalState::new(1, vec![], vec![], vec![], empty_policy(1));
        let ctx = WorkerContext::new(shared, local);

        assert!(ctx.try_find_space(10).is_some());
        assert!(ctx.try_find_space(55).is_some());
        assert!(ctx.try_find_space(100).is_none());
    }
}

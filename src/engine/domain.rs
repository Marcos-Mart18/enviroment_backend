//! Pure in-memory domain model for the schedule engine.
//!
//! These types are NOT the prost-generated wire types. They are produced by
//! converting proto payloads (see `grpc/service.rs`) and carry only the data
//! the engine needs internally. Newtypes like [`MinuteOfDay`] and [`WeekDay`]
//! make illegal states unrepresentable at the type level.
//!
//! Naming convention: proto type `FooPayload` → domain type `Foo`.

use std::collections::HashMap;

// ─────────────────────────────────────────────
// Value types (newtype wrappers)
// ─────────────────────────────────────────────

/// Minutes since midnight (0..=1440). Newtype for type-safety so a `start_time`
/// cannot accidentally be confused with a `capacity` int.
#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
pub struct MinuteOfDay(pub u16);

impl MinuteOfDay {
    /// Convert a proto `int32` time into a bounds-checked `MinuteOfDay`.
    pub fn from_proto(v: i32) -> Self {
        MinuteOfDay(v.clamp(0, 1440) as u16)
    }

    /// Raw minutes value.
    pub fn as_u16(self) -> u16 {
        self.0
    }
}

/// Week day: 1 = Monday … 7 = Sunday.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash)]
pub struct WeekDay(pub u8);

impl WeekDay {
    pub fn from_proto(v: i32) -> Self {
        WeekDay(v.clamp(1, 7) as u8)
    }
}

/// A time window `[start, end)` within a single day.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct TimeWindow {
    pub start: MinuteOfDay,
    pub end: MinuteOfDay,
}

impl TimeWindow {
    pub fn new(start: MinuteOfDay, end: MinuteOfDay) -> Self {
        TimeWindow { start, end }
    }

    /// Duration of the window in minutes. Saturates at 0 for reversed windows.
    pub fn duration_minutes(&self) -> u16 {
        self.end.0.saturating_sub(self.start.0)
    }

    /// True if this window overlaps `other` (half-open intervals).
    pub fn overlaps(&self, other: &TimeWindow) -> bool {
        self.start < other.end && other.start < self.end
    }

    /// True if this window fully contains `other`.
    pub fn contains(&self, other: &TimeWindow) -> bool {
        self.start <= other.start && other.end <= self.end
    }
}

// ─────────────────────────────────────────────
// Shared-resource domain types (live in DashMap)
// ─────────────────────────────────────────────

/// An academic space (room / lab). Lives in [`crate::engine::state::SharedState`].
///
/// Shared across all faculties — requires DashMap for concurrent access.
#[derive(Debug, Clone)]
pub struct AcademicSpace {
    pub id: i64,
    pub capacity: u32,
    pub id_building: i64,
    pub id_floor: i64,
}

/// A "general teacher" who teaches in more than one faculty. Lives in
/// [`crate::engine::state::SharedState`] because multiple faculty workers may
/// need to read/write their availability simultaneously.
#[derive(Debug, Clone)]
pub struct GeneralTeacher {
    pub id: i64,
    /// Availability windows per week day.
    pub availability: HashMap<WeekDay, Vec<TimeWindow>>,
}

// ─────────────────────────────────────────────
// Per-faculty domain types (live in ThreadLocalState)
// ─────────────────────────────────────────────

/// A teacher who belongs exclusively to one faculty. No cross-faculty sharing.
#[derive(Debug, Clone)]
pub struct LocalTeacher {
    pub id: i64,
    pub availability: HashMap<WeekDay, Vec<TimeWindow>>,
}

/// A student group within a faculty.
#[derive(Debug, Clone)]
pub struct StudentGroup {
    pub id: i64,
    pub capacity: u32,
}

/// An authoritative placement carried by a locked/pinned assignment.
///
/// When a `CourseAssignment` has `locked_placement = Some(..)`, the solver
/// MUST honour this position exactly and treat the corresponding slots as
/// immovable obstacles during the search for other assignments.
#[derive(Debug, Clone, Copy)]
pub struct LockedPlacement {
    pub id_academic_space: i64,
    pub week_day: WeekDay,
    pub start: MinuteOfDay,
    pub end: MinuteOfDay,
}

/// The unit of work the engine must schedule.
#[derive(Debug, Clone)]
pub struct CourseAssignment {
    pub id: i64,
    pub id_teacher: i64,
    pub id_group: i64,
    pub group_capacity: u32,
    pub total_hours: u32,
    pub assigned_hours: u32,
    pub is_splittable: bool,
    /// If `is_splittable`, each generated block is exactly `split_hours` long.
    pub split_hours: u32,
    /// Scheduling priority. Higher = schedule first.
    pub priority: i32,
    /// `Some` if this assignment is pinned by the client. Drives the
    /// re-planning path in the solver.
    pub locked_placement: Option<LockedPlacement>,
}

/// The per-faculty scheduling policy (hard/soft constraints).
#[derive(Debug, Clone)]
pub struct FacultyPolicy {
    pub id_faculty: i64,
    pub max_consecutive_hours: u32,
    pub travel_margin_minutes: u32,
    pub day_start: MinuteOfDay,
    pub day_end: MinuteOfDay,
    /// Anti-gap policy: max minutes allowed between consecutive classes of same student group.
    /// 0 = zero-gap (no gaps allowed); > 0 = tolerance.
    pub max_student_gap_minutes: u32,
}

// ─────────────────────────────────────────────
// Output types
// ─────────────────────────────────────────────

/// A successfully placed block. Maps 1:1 to proto `ScheduledBlock`.
#[derive(Debug, Clone)]
pub struct ScheduledBlock {
    pub id_course_assignment: i64,
    pub id_academic_space: i64,
    pub week_day: WeekDay,
    pub start: MinuteOfDay,
    pub end: MinuteOfDay,
}

/// An assignment that could not be scheduled. Maps to proto `UnresolvedConflict`.
#[derive(Debug, Clone)]
pub struct UnresolvedConflict {
    pub id_course_assignment: i64,
    pub reason: String,
    pub retry_count: u32,
    /// Machine-readable category — see `solver::ReasonCode`.
    pub reason_code: String,
}

// ─────────────────────────────────────────────
// Tests
// ─────────────────────────────────────────────

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn minute_of_day_clamps_out_of_range() {
        assert_eq!(MinuteOfDay::from_proto(-10).0, 0);
        assert_eq!(MinuteOfDay::from_proto(2000).0, 1440);
        assert_eq!(MinuteOfDay::from_proto(480).0, 480);
    }

    #[test]
    fn week_day_clamps() {
        assert_eq!(WeekDay::from_proto(0).0, 1);
        assert_eq!(WeekDay::from_proto(9).0, 7);
        assert_eq!(WeekDay::from_proto(3).0, 3);
    }

    #[test]
    fn time_window_overlaps_correctly() {
        let a = TimeWindow::new(MinuteOfDay(480), MinuteOfDay(600)); // 08:00–10:00
        let b = TimeWindow::new(MinuteOfDay(540), MinuteOfDay(660)); // 09:00–11:00
        let c = TimeWindow::new(MinuteOfDay(600), MinuteOfDay(720)); // 10:00–12:00 (touching)
        assert!(a.overlaps(&b));
        assert!(!a.overlaps(&c), "half-open windows must not overlap at the boundary");
    }

    #[test]
    fn time_window_duration() {
        let w = TimeWindow::new(MinuteOfDay(480), MinuteOfDay(600));
        assert_eq!(w.duration_minutes(), 120);
    }
}

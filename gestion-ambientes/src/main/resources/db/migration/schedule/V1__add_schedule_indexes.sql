-- ============================================================
-- Índices para el módulo SCHEDULE
-- ============================================================

-- Schedule (joins hacia environment y course)
CREATE INDEX IF NOT EXISTS idx_schedule_academic_space
    ON schedule.schedule (id_academic_space);

CREATE INDEX IF NOT EXISTS idx_schedule_course_assignment
    ON schedule.schedule (id_course_assignment);

CREATE INDEX IF NOT EXISTS idx_schedule_week_name
    ON schedule.schedule (id_week_name);

CREATE INDEX IF NOT EXISTS idx_schedule_active
    ON schedule.schedule (id_schedule)
    WHERE is_active = true;

-- Schedule Assignment
CREATE INDEX IF NOT EXISTS idx_schedule_assignment_schedule
    ON schedule.schedule_assignment (id_schedule);

CREATE INDEX IF NOT EXISTS idx_schedule_assignment_type
    ON schedule.schedule_assignment (id_type_assignment);

CREATE INDEX IF NOT EXISTS idx_schedule_assignment_group
    ON schedule.schedule_assignment (id_group);

CREATE INDEX IF NOT EXISTS idx_schedule_assignment_active
    ON schedule.schedule_assignment (id_schedule_assignment)
    WHERE is_active = true;

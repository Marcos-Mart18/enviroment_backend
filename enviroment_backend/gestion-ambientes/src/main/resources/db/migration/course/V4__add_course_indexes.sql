-- ============================================================
-- Índices adicionales para el módulo COURSE
-- Objetivo: acelerar joins frecuentes y filtros por activos
-- ============================================================

-- Índices sobre claves foráneas
CREATE INDEX IF NOT EXISTS idx_course_assignment_course
    ON course.course_assignment (id_course);

CREATE INDEX IF NOT EXISTS idx_course_assignment_teacher
    ON course.course_assignment (id_teacher);

CREATE INDEX IF NOT EXISTS idx_course_assignment_catalog
    ON course.course_assignment (id_academic_catalog);

CREATE INDEX IF NOT EXISTS idx_course_groups_assignment
    ON course.groups (id_course_assignment);

CREATE INDEX IF NOT EXISTS idx_course_teacher_user_profile
    ON course.teacher (id_user_profile);

-- Índices parciales para flags de estado
CREATE INDEX IF NOT EXISTS idx_course_courses_active
    ON course.courses (id_course)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_course_assignment_active
    ON course.course_assignment (id_course_assignment)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_course_groups_active
    ON course.groups (id_group)
    WHERE is_active = true;

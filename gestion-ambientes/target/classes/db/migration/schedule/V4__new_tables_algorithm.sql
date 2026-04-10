-- =============================================================================
-- NUEVAS TABLAS PARA ALGORITMO DE GENERACIÓN DE HORARIOS
-- Agregar al schema existente
-- =============================================================================

-- -----------------------------------------------------------------------------
-- Tabla: FACULTY_POLICY (Políticas de la facultad)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS faculty_policy (
    id_faculty_policy bigserial PRIMARY KEY,
    start_time time NOT NULL DEFAULT '07:30:00',
    end_time time NOT NULL DEFAULT '22:20:00',
    travel_margin_minutes int NOT NULL DEFAULT 5,
    max_hours_per_day int NOT NULL DEFAULT 8,
    max_consecutive_hours int NOT NULL DEFAULT 4,
    allow_split boolean NOT NULL DEFAULT true,
    min_hours_available_margin int NOT NULL DEFAULT 2,
    is_active boolean DEFAULT true,
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp DEFAULT CURRENT_TIMESTAMP
);

-- -----------------------------------------------------------------------------
-- Tabla: TEACHER_AVAILABILITY (Disponibilidad de docentes)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS teacher_availability (
    id_availability bigserial PRIMARY KEY,
    id_teacher bigint NOT NULL,
    id_week_day int NOT NULL,
    start_time time NOT NULL,
    end_time time NOT NULL,
    is_available boolean NOT NULL DEFAULT true,
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_availability_teacher FOREIGN KEY (id_teacher) REFERENCES teacher(id_teacher),
    CONSTRAINT fk_availability_week_day FOREIGN KEY (id_week_day) REFERENCES week_day(id_week_day),
    CONSTRAINT uk_teacher_day_time UNIQUE (id_teacher, id_week_day, start_time)
);

-- -----------------------------------------------------------------------------
-- Tabla: COURSE_ASSIGNMENT (Asignación de cursos - ampliada)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS course_assignment (
    id_course_assignment bigserial PRIMARY KEY,
    id_course bigint NOT NULL,
    id_teacher bigint NOT NULL,
    id_group bigint NOT NULL,
    id_academic_space bigint,
    total_hours int NOT NULL,
    assigned_hours int NOT NULL DEFAULT 0,
    is_splittable boolean NOT NULL DEFAULT true,
    split_hours int DEFAULT 2,
    priority int NOT NULL DEFAULT 1,
    is_assigned boolean NOT NULL DEFAULT false,
    assigned_at timestamp,
    is_active boolean DEFAULT true,
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ca_course FOREIGN KEY (id_course) REFERENCES courses(id_course),
    CONSTRAINT fk_ca_teacher FOREIGN KEY (id_teacher) REFERENCES teacher(id_teacher),
    CONSTRAINT fk_ca_group FOREIGN KEY (id_group) REFERENCES groups(id_group),
    CONSTRAINT fk_ca_space FOREIGN KEY (id_academic_space) REFERENCES academic_space(id_academic_space)
);

-- -----------------------------------------------------------------------------
-- Tabla: FACULTY_WORK_DAYS (Días laborales por facultad/carrera)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS faculty_work_days (
    id_work_day bigserial PRIMARY KEY,
    id_professional_school int,
    id_week_day int NOT NULL,
    is_work_day boolean NOT NULL DEFAULT true,
    CONSTRAINT fk_work_day_school FOREIGN KEY (id_professional_school) REFERENCES professional_school(id_professional_school),
    CONSTRAINT fk_work_day_day FOREIGN KEY (id_week_day) REFERENCES week_day(id_week_day)
);

-- -----------------------------------------------------------------------------
-- Tabla: SCHEDULE_CONFLICT (Registro de conflictos)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS schedule_conflict (
    id_conflict bigserial PRIMARY KEY,
    id_course_assignment bigint NOT NULL,
    conflict_type varchar(50) NOT NULL,
    conflict_description text,
    attempted_time time,
    attempted_day int,
    attempted_space bigint,
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_conflict_assignment FOREIGN KEY (id_course_assignment) REFERENCES course_assignment(id_course_assignment)
);

-- -----------------------------------------------------------------------------
-- Tabla: GENERATION_LOG (Log de generación de horarios)
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS generation_log (
    id_log bigserial PRIMARY KEY,
    generation_date timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_assignments int,
    successful_assignments int,
    failed_assignments int,
    execution_time_seconds int,
    status varchar(20) NOT NULL,
    observations text
);

-- -----------------------------------------------------------------------------
-- ÍNDICES PARA MEJORAR RENDIMIENTO
-- -----------------------------------------------------------------------------
CREATE INDEX idx_teacher_availability_teacher ON teacher_availability(id_teacher);
CREATE INDEX idx_teacher_availability_day ON teacher_availability(id_week_day);
CREATE INDEX idx_course_assignment_course ON course_assignment(id_course);
CREATE INDEX idx_course_assignment_teacher ON course_assignment(id_teacher);
CREATE INDEX idx_course_assignment_group ON course_assignment(id_group);
CREATE INDEX idx_course_assignment_assigned ON course_assignment(is_assigned);
CREATE INDEX idx_schedule_conflict_assignment ON schedule_conflict(id_course_assignment);

-- -----------------------------------------------------------------------------
-- INSERTAR DATOS INICIALES
-- -----------------------------------------------------------------------------

-- Faculty Policy (políticas por defecto)
INSERT INTO faculty_policy (start_time, end_time, travel_margin_minutes, max_hours_per_day, max_consecutive_hours, allow_split, min_hours_available_margin)
VALUES 
    ('07:30:00', '22:20:00', 5, 8, 4, true, 2)
ON CONFLICT DO NOTHING;

-- Faculty Work Days (días laborales por defecto - Lunes a Sábado)
INSERT INTO faculty_work_days (id_professional_school, id_week_day, is_work_day)
SELECT NULL, id_week_day, true FROM week_day WHERE id_week_day <= 6
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- VISTA: V_SCHEDULE_DETAILS (Vista para visualizar horarios)
-- -----------------------------------------------------------------------------
CREATE OR REPLACE VIEW v_schedule_details AS
SELECT 
    s.id_schedule,
    s.start_time,
    s.end_time,
    s.is_active,
    ac.space_name as academic_space_name,
    ac.capacity as academic_space_capacity,
    wd.name as week_day_name,
    th.type_hour as type_hour_name,
    c.code as course_code,
    c.name as course_name,
    t.name as teacher_name,
    t.last_name as teacher_last_name,
    g.group_number,
    cy.name as cycle_name,
    ps.name as professional_school_name
FROM schedule s
JOIN academic_space ac ON s.id_academic_space = ac.id_academic_space
JOIN week_day wd ON s.id_week_day = wd.id_week_day
LEFT JOIN type_hour th ON s.id_type_hour = th.id_type_hour
LEFT JOIN course_assignment ca ON s.id_schedule = ca.id_course_assignment
LEFT JOIN courses c ON ca.id_course = c.id_course
LEFT JOIN teacher t ON ca.id_teacher = t.id_teacher
LEFT JOIN groups g ON ca.id_group = g.id_group
LEFT JOIN cycle cy ON g.id_cycle = cy.id_cycle
LEFT JOIN professional_school ps ON cy.id_professional_school = ps.id_professional_school;

-- -----------------------------------------------------------------------------
-- VERIFICACIÓN
-- -----------------------------------------------------------------------------
SELECT 'Tablas creadas exitosamente' as result;

SELECT 'faculty_policy' as table_name, COUNT(*) as count FROM faculty_policy
UNION ALL SELECT 'teacher_availability', COUNT(*) FROM teacher_availability
UNION ALL SELECT 'course_assignment', COUNT(*) FROM course_assignment
UNION ALL SELECT 'faculty_work_days', COUNT(*) FROM faculty_work_days
UNION ALL SELECT 'schedule_conflict', COUNT(*) FROM schedule_conflict
UNION ALL SELECT 'generation_log', COUNT(*) FROM generation_log;
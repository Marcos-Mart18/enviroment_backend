-- ==============================================================================
-- 1. CORRECCIÓN CRÍTICA ESTRUCTURAL - schedule con id_course_assignment
-- ==============================================================================

ALTER TABLE public.schedule ADD COLUMN id_course_assignment int8 NOT NULL DEFAULT 1;

ALTER TABLE public.schedule ADD CONSTRAINT fk_sched_assignment 
FOREIGN KEY (id_course_assignment) REFERENCES public.course_assignment(id_course_assignment);

CREATE INDEX idx_sched_ca ON public.schedule USING btree (id_course_assignment);

-- ==============================================================================
-- 2. CAMPOS ENTERPRISE PARA EL MOTOR EN RUST Y JAVA
-- ==============================================================================

ALTER TABLE public.schedule ADD COLUMN is_locked bool DEFAULT false NOT NULL;
ALTER TABLE public.schedule ADD COLUMN status varchar(20) DEFAULT 'BORRADOR' NOT NULL;

ALTER TABLE public.groups ADD COLUMN preferred_shift varchar(20) DEFAULT 'MANANA' NOT NULL;

ALTER TABLE public.courses ADD COLUMN is_heavy bool DEFAULT false NOT NULL;

-- ==============================================================================
-- 3. VISTA ACTUALIZADA
-- ==============================================================================

DROP VIEW IF EXISTS public.v_schedule_details;

CREATE OR REPLACE VIEW public.v_schedule_details AS 
SELECT 
    s.id_schedule,
    s.start_time,
    s.end_time,
    s.is_active,
    s.is_locked,
    s.status,
    ac.space_name AS academic_space_name,
    ac.capacity AS academic_space_capacity,
    wd.name AS week_day_name,
    th.type_hour AS type_hour_name,
    c.code AS course_code,
    c.name AS course_name,
    c.is_heavy,
    t.name AS teacher_name,
    t.last_name AS teacher_last_name,
    g.group_number,
    g.preferred_shift,
    cy.name AS cycle_name,
    ps.name AS professional_school_name
FROM schedule s
JOIN academic_space ac ON s.id_academic_space = ac.id_academic_space
JOIN week_day wd ON s.id_week_day = wd.id_week_day
LEFT JOIN type_hour th ON s.id_type_hour = th.id_type_hour
LEFT JOIN course_assignment ca ON s.id_course_assignment = ca.id_course_assignment
LEFT JOIN courses c ON ca.id_course = c.id_course
LEFT JOIN teacher t ON ca.id_teacher = t.id_teacher
LEFT JOIN groups g ON ca.id_group = g.id_group
LEFT JOIN cycle cy ON g.id_cycle = cy.id_cycle
LEFT JOIN professional_school ps ON cy.id_professional_school = ps.id_professional_school;
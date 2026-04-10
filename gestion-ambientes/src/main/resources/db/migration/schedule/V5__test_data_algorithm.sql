-- =============================================================================
-- DATOS DE PRUEBA PARA NUEVAS TABLAS DEL ALGORITMO
-- =============================================================================

-- -----------------------------------------------------------------------------
-- Teacher Availability (disponibilidad de docentes)
-- -----------------------------------------------------------------------------

-- Docente 1 - Juan Carlos García López (id 1)
INSERT INTO teacher_availability (id_teacher, id_week_day, start_time, end_time, is_available) VALUES 
(1, 1, '08:00:00', '12:00:00', true),
(1, 1, '14:00:00', '18:00:00', true),
(1, 2, '08:00:00', '12:00:00', true),
(1, 2, '14:00:00', '18:00:00', true),
(1, 3, '08:00:00', '12:00:00', true),
(1, 3, '14:00:00', '18:00:00', true),
(1, 4, '08:00:00', '12:00:00', true),
(1, 4, '14:00:00', '18:00:00', true),
(1, 5, '08:00:00', '12:00:00', true),
(1, 5, '14:00:00', '16:00:00', true),
(1, 6, '09:00:00', '13:00:00', true);

-- Docente 2 - María Elena Rodríguez Pérez (id 2)
INSERT INTO teacher_availability (id_teacher, id_week_day, start_time, end_time, is_available) VALUES 
(2, 1, '07:30:00', '12:30:00', true),
(2, 1, '13:00:00', '17:00:00', true),
(2, 2, '07:30:00', '12:30:00', true),
(2, 3, '07:30:00', '12:30:00', true),
(2, 3, '13:00:00', '17:00:00', true),
(2, 4, '07:30:00', '12:30:00', true),
(2, 5, '07:30:00', '12:30:00', true),
(2, 6, '08:00:00', '12:00:00', true);

-- Docente 3 - Pedro Antonio Martínez Silva (id 3)
INSERT INTO teacher_availability (id_teacher, id_week_day, start_time, end_time, is_available) VALUES 
(3, 1, '09:00:00', '13:00:00', true),
(3, 1, '15:00:00', '19:00:00', true),
(3, 2, '09:00:00', '13:00:00', true),
(3, 2, '15:00:00', '19:00:00', true),
(3, 3, '09:00:00', '13:00:00', true),
(3, 4, '09:00:00', '13:00:00', true),
(3, 5, '09:00:00', '13:00:00', true);

-- Docente 4 - Ana Sofía López Torres (id 4)
INSERT INTO teacher_availability (id_teacher, id_week_day, start_time, end_time, is_available) VALUES 
(4, 1, '08:00:00', '14:00:00', true),
(4, 2, '08:00:00', '14:00:00', true),
(4, 3, '08:00:00', '14:00:00', true),
(4, 4, '10:00:00', '16:00:00', true),
(4, 5, '08:00:00', '12:00:00', true);

-- Docente 5 - Carlos Eduardo Fernández Ruiz (id 5)
INSERT INTO teacher_availability (id_teacher, id_week_day, start_time, end_time, is_available) VALUES 
(5, 1, '07:30:00', '11:30:00', true),
(5, 2, '07:30:00', '11:30:00', true),
(5, 2, '13:00:00', '17:00:00', true),
(5, 3, '07:30:00', '11:30:00', true),
(5, 4, '07:30:00', '11:30:00', true),
(5, 4, '13:00:00', '17:00:00', true),
(5, 5, '07:30:00', '11:30:00', true),
(5, 6, '08:00:00', '12:00:00', true);

-- -----------------------------------------------------------------------------
-- Course Assignments (asignaciones de cursos con docente y grupo)
-- -----------------------------------------------------------------------------

-- Asignación 1: Matemáticas I -> Docente 1 -> Grupo 1 (Ciclo 1, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (1, 1, 1, 4, 0, true, 2, 1, false);

-- Asignación 2: Física I -> Docente 2 -> Grupo 3 (Ciclo 2, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (2, 2, 3, 4, 0, true, 2, 1, false);

-- Asignación 3: Química General -> Docente 3 -> Grupo 1 (Ciclo 1, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (3, 3, 1, 3, 0, false, 3, 2, false);

-- Asignación 4: Programación I -> Docente 4 -> Grupo 2 (Ciclo 1, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (4, 4, 2, 4, 0, true, 2, 1, false);

-- Asignación 5: Base de Datos -> Docente 5 -> Grupo 4 (Ciclo 2, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (5, 5, 4, 4, 0, true, 2, 1, false);

-- Asignación 6: Algoritmos -> Docente 1 -> Grupo 4 (Ciclo 2, Ing. Sistemas)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (6, 1, 4, 4, 0, true, 2, 1, false);

-- Asignación 7: Estadística -> Docente 2 -> Grupo 5 (Ciclo 3, Ing. Civil)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (7, 2, 5, 3, 0, false, 3, 2, false);

-- Asignación 8: Comunicación -> Docente 3 -> Grupo 6 (Ciclo 1, Medicina)
INSERT INTO course_assignment (id_course, id_teacher, id_group, total_hours, assigned_hours, is_splittable, split_hours, priority, is_assigned)
VALUES (8, 3, 6, 2, 0, false, 2, 3, false);

-- -----------------------------------------------------------------------------
-- VERIFICACIÓN
-- -----------------------------------------------------------------------------
SELECT 'Datos de prueba insertados' as result;

SELECT 'teacher_availability' as table_name, COUNT(*) as count FROM teacher_availability
UNION ALL SELECT 'course_assignment', COUNT(*) FROM course_assignment;

SELECT * FROM course_assignment;
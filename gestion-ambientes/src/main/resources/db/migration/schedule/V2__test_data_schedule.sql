-- =============================================================================
-- DATOS DE PRUEBA PARA SCHEDULE Y MÓDULO ENVIRONMENT
-- Ejecutar después de V1__add_schedule_indexes.sql
-- =============================================================================

-- -----------------------------------------------------------------------------
-- Tabla: STATE (estados de espacios)
-- -----------------------------------------------------------------------------
INSERT INTO state (name, is_active) VALUES 
    ('Disponible', true),
    ('Ocupado', true),
    ('Mantenimiento', true),
    ('Reservado', true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: TYPE_ACADEMIC_SPACE (tipos de espacios)
-- -----------------------------------------------------------------------------
INSERT INTO type_academic_space (name, is_active) VALUES 
    ('Aula', true),
    ('Laboratorio', true),
    ('Auditorio', true),
    ('Taller', true),
    ('Sala de Reuniones', true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: BUILDING (edificios)
-- -----------------------------------------------------------------------------
INSERT INTO building (name, is_active) VALUES 
    ('Edificio Principal', true),
    ('Edificio de Laboratorios', true),
    ('Edificio Administrativo', true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: FLAT (pisos/edificios) - NOTA: la tabla en BD es 'floor', pero @Table dice 'flat'
-- -----------------------------------------------------------------------------
INSERT INTO floor (floor_number, is_active, id_building) VALUES 
    (1, true, 1),
    (2, true, 1),
    (3, true, 1),
    (1, true, 2),
    (2, true, 2),
    (1, true, 3)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: ACADEMIC_SPACE (espacios físicos)
-- -----------------------------------------------------------------------------
INSERT INTO academic_space (space_name, observation, capacity, is_active, id_state, id_floor, id_type_academic_space) VALUES 
    ('Aula 101', 'Aula principal del primer piso', 40, true, 1, 1, 1),
    ('Aula 102', 'Aula secundaria', 35, true, 1, 1, 1),
    ('Aula 201', 'Aula del segundo piso', 45, true, 1, 2, 1),
    ('Aula 202', 'Aula grande', 50, true, 1, 2, 1),
    ('Laboratorio 001', 'Laboratorio de Computación', 30, true, 1, 4, 2),
    ('Laboratorio 002', 'Laboratorio de Física', 25, true, 1, 4, 2),
    ('Auditorio Principal', 'Auditorio grande', 200, true, 1, 1, 3),
    ('Taller de Electrónica', 'Taller especializado', 20, true, 2, 5, 4),
    ('Sala de Reuniones 1', 'Sala de reuniones ejecutiva', 15, true, 1, 6, 5)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: TYPE_HOUR (tipos de horario)
-- -----------------------------------------------------------------------------
INSERT INTO type_hour (type_hour) VALUES 
    ('Entrada'),
    ('Receso'),
    ('Salida')
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: WEEK_DAY (días de la semana)
-- -----------------------------------------------------------------------------
INSERT INTO week_day (name, is_active) VALUES 
    ('Lunes', true),
    ('Martes', true),
    ('Miércoles', true),
    ('Jueves', true),
    ('Viernes', true),
    ('Sábado', true),
    ('Domingo', false)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- Tabla: TYPE_ASSIGNMENT (tipos de asignación)
-- -----------------------------------------------------------------------------
INSERT INTO type_assignment (name, is_active) VALUES 
    ('Clase', true),
    ('Examen', true),
    ('Evento', true),
    ('Mantenimiento', true)
ON CONFLICT DO NOTHING;
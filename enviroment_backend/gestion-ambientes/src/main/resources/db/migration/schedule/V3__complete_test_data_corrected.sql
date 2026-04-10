-- =============================================================================
-- DATOS COMPLETOS DE PRUEBA PARA TODOS LOS MÓDULOS - CORREGIDO
-- =============================================================================

-- -----------------------------------------------------------------------------
-- MÓDULO: COURSE - Datos relacionados (estructura real de la BD)
-- -----------------------------------------------------------------------------

-- COURSE TYPE (sin is_active)
INSERT INTO course_type (name) VALUES 
    ('Regular'),
    ('Electivo'),
    ('Taller'),
    ('Laboratorio'),
    ('Seminario')
ON CONFLICT DO NOTHING;

-- FACULTY (sin is_active)
INSERT INTO faculty (name) VALUES 
    ('Facultad de Ingeniería'),
    ('Facultad de Medicina'),
    ('Facultad de Derecho'),
    ('Facultad de Ciencias'),
    ('Facultad de Educación')
ON CONFLICT DO NOTHING;

-- PROFESSIONAL SCHOOL (sin is_active)
INSERT INTO professional_school (name, id_faculty) VALUES 
    ('Ingeniería de Sistemas', 1),
    ('Ingeniería Civil', 1),
    ('Ingeniería Electrónica', 1),
    ('Medicina Humana', 2),
    ('Enfermería', 2),
    ('Derecho', 3),
    ('Ciencias Biológicas', 4),
    ('Educación Inicial', 5),
    ('Educación Primaria', 5)
ON CONFLICT DO NOTHING;

-- CYCLE (con id_professional_school como FK)
INSERT INTO cycle (name, id_professional_school) VALUES 
    ('I Ciclo', 1),
    ('II Ciclo', 1),
    ('III Ciclo', 1),
    ('IV Ciclo', 1),
    ('V Ciclo', 1),
    ('I Ciclo', 4),
    ('II Ciclo', 4),
    ('I Ciclo', 6),
    ('II Ciclo', 6)
ON CONFLICT DO NOTHING;

-- PLAN (sin FK a professional_school, sin is_active)
INSERT INTO plan (name) VALUES 
    ('Plan 2020 - Ingeniería de Sistemas'),
    ('Plan 2021 - Ingeniería Civil'),
    ('Plan 2019 - Medicina Humana'),
    ('Plan 2022 - Derecho'),
    ('Plan 2020 - Ciencias Biológicas')
ON CONFLICT DO NOTHING;

-- ACADEMIC CATALOG (sin description, sin is_active)
INSERT INTO academic_catalog (code, name) VALUES 
    ('MAT101', 'Matemáticas I'),
    ('FIS101', 'Física I'),
    ('QUI101', 'Química General'),
    ('PRO101', 'Programación I'),
    ('BD101', 'Base de Datos I'),
    ('ALG201', 'Algoritmos'),
    ('EST201', 'Estadística'),
    ('COM101', 'Comunicación'),
    ('ETI101', 'Ética Profesional'),
    ('GPR101', 'Gestión de Proyectos')
ON CONFLICT DO NOTHING;

-- TEACHERS (name, last_name, email, is_active - sin document_number)
INSERT INTO teacher (name, last_name, email, is_active) VALUES 
    ('Juan Carlos', 'García López', 'juan.garcia@upeu.edu.pe', true),
    ('María Elena', 'Rodríguez Pérez', 'maria.rodriguez@upeu.edu.pe', true),
    ('Pedro Antonio', 'Martínez Silva', 'pedro.martinez@upeu.edu.pe', true),
    ('Ana Sofía', 'López Torres', 'ana.lopez@upeu.edu.pe', true),
    ('Carlos Eduardo', 'Fernández Ruiz', 'carlos.fernandez@upeu.edu.pe', true),
    ('Laura Isabel', 'Vega Mendoza', 'laura.vega@upeu.edu.pe', true),
    ('Roberto Carlos', 'Chávez Díaz', 'roberto.chavez@upeu.edu.pe', true),
    ('Carmen Rosa', 'Flores Romero', 'carmen.flores@upeu.edu.pe', true)
ON CONFLICT DO NOTHING;

-- GROUPS (group_number, capacity, id_cycle)
INSERT INTO groups (group_number, capacity, id_cycle) VALUES 
    ('A', 30, 1),
    ('B', 30, 1),
    ('A', 35, 2),
    ('B', 35, 2),
    ('A', 40, 3),
    ('A', 25, 6),
    ('B', 25, 6),
    ('A', 30, 8)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- MÓDULO: INVENTORY - Datos de recursos
-- -----------------------------------------------------------------------------

-- CATEGORY RESOURCE
INSERT INTO category_resource (name) VALUES 
    ('Tecnología'),
    ('Muebles'),
    ('Audiovisual'),
    ('Redes'),
    ('Seguridad'),
    ('Limpieza'),
    ('Oficina'),
    ('Laboratorio')
ON CONFLICT DO NOTHING;

-- RESOURCE TYPE (requiere id_category_resource)
INSERT INTO resource_type (name, id_category_resource) VALUES 
    ('Equipo de Cómputo', 1),
    ('Mobiliario', 2),
    ('Equipo de Audio', 3),
    ('Equipo de Video', 3),
    ('Impresora', 1),
    ('Proyector', 3),
    ('Escáner', 1),
    ('Router', 4),
    ('Switch', 4),
    ('Servidor', 1)
ON CONFLICT DO NOTHING;

-- RESOURCES (code, stock, sin name, description, serial, barcode, etc.)
INSERT INTO resource (code, stock, observation, id_resource_type) VALUES 
    ('LAP-DELL-001', 1, 'Laptop Dell XPS 15', 1),
    ('LAP-HP-002', 1, 'Laptop HP Pavilion', 1),
    ('DESK-LEN-003', 1, 'Desktop Lenovo ThinkCentre', 1),
    ('MON-SAM-004', 1, 'Monitor Samsung 24"', 1),
    ('PRO-EPS-005', 1, 'Proyector Epson Full HD', 6),
    ('PRO-BENQ-006', 1, 'Proyector BenQ HD', 6),
    ('IMP-HP-007', 1, 'Impresora HP LaserJet', 5),
    ('IMP-CAN-008', 1, 'Impresora Canon Multifuncional', 5),
    ('ESC-EPS-009', 1, 'Escáner de documentos', 7),
    ('ROU-CIS-010', 1, 'Router Cisco empresarial', 8),
    ('SW-TP-011', 1, 'Switch TP-Link 24 puertos', 9),
    ('SER-DELL-012', 1, 'Servidor Dell PowerEdge', 10),
    ('ESCRIT-013', 1, 'Escritorio de madera 1.2m', 2),
    ('SILLA-014', 1, 'Silla ergonómica', 2),
    ('PIZ-INT-015', 1, 'Pizarra interactiva', 4),
    ('AUDIO-016', 1, 'Sistema de audio', 3),
    ('CAM-IP-017', 1, 'Cámara IP exterior', 5),
    ('ASP-LIM-018', 1, 'Aspiradora industrial', 6),
    ('KIT-LIM-019', 1, 'Kit de limpieza', 6),
    ('TEL-IP-020', 1, 'Teléfono VoIP', 7)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- MÓDULO: INCIDENT - Datos de incidentes
-- -----------------------------------------------------------------------------

-- SEVERITY (ya tiene datos de V2)
-- STATUS (ya tiene datos de V2)

-- INCIDENTS (estructura real: id_reported_by obligatorio, id_resolved_by optional)
-- Primero verificar que haya user_profile
SELECT 'Verificando user_profile...' as info;
SELECT COUNT(*) FROM user_profile;

-- INSERT incident usando id_reported_by = 1 (asumiendo que existe)
INSERT INTO incident (title, description, id_reported_by, id_academic_space, id_severity, id_status, is_active) VALUES 
    ('Proyector no enciende', 'El proyector del Aula 101 no enciende al conectar la laptop', 1, 1, 3, 1, true),
    ('Computadora lenta', 'La laptop Dell XPS 15 funciona muy lentamente', 1, 1, 4, 2, true),
    ('Silla dañada', 'Una silla tiene una pata suelta', 1, 2, 4, 1, true),
    ('Fuga de agua', 'Hay una fuga de agua en el baño del piso 2', 1, 5, 2, 3, true),
    ('Cámara fuera de línea', 'La cámara del edificio principal no responde', 1, 1, 2, 2, true),
    ('Impresora atascada', 'La impresora tiene un atasco de papel', 1, 7, 4, 1, true),
    ('Router sin conexión', 'El router del Laboratorio 001 no tiene internet', 1, 5, 3, 3, true),
    ('Pizarra dañada', 'La pizarra táctil no responde al toque', 1, 3, 3, 4, true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- VERIFICACIÓN FINAL
-- -----------------------------------------------------------------------------
SELECT 'DATOS INSERTADOS:' as result;
SELECT 'course_type' as table_name, COUNT(*) as count FROM course_type
UNION ALL SELECT 'faculty', COUNT(*) FROM faculty
UNION ALL SELECT 'professional_school', COUNT(*) FROM professional_school
UNION ALL SELECT 'cycle', COUNT(*) FROM cycle
UNION ALL SELECT 'plan', COUNT(*) FROM plan
UNION ALL SELECT 'academic_catalog', COUNT(*) FROM academic_catalog
UNION ALL SELECT 'teacher', COUNT(*) FROM teacher
UNION ALL SELECT 'groups', COUNT(*) FROM groups
UNION ALL SELECT 'category_resource', COUNT(*) FROM category_resource
UNION ALL SELECT 'resource_type', COUNT(*) FROM resource_type
UNION ALL SELECT 'resource', COUNT(*) FROM resource
UNION ALL SELECT 'incident', COUNT(*) FROM incident;
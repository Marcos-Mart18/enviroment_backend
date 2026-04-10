-- =============================================================================
-- DATOS COMPLETOS DE PRUEBA PARA TODOS LOS MÓDULOS
-- Ejecutar después de V2__test_data_schedule.sql
-- =============================================================================

-- -----------------------------------------------------------------------------
-- MÓDULO: COURSE - Datos relacionados
-- -----------------------------------------------------------------------------

-- COURSE TYPE (tipos de curso)
INSERT INTO course_type (name, is_active) VALUES 
    ('Regular', true),
    ('Electivo', true),
    ('Taller', true),
    ('Laboratorio', true),
    ('Seminario', true)
ON CONFLICT DO NOTHING;

-- CYCLE (ciclos académicos)
INSERT INTO cycle (cycle_number, name, is_active) VALUES 
    (1, 'I Ciclo', true),
    (2, 'II Ciclo', true),
    (3, 'III Ciclo', true),
    (4, 'IV Ciclo', true),
    (5, 'V Ciclo', true),
    (6, 'VI Ciclo', true),
    (7, 'VII Ciclo', true),
    (8, 'VIII Ciclo', true),
    (9, 'IX Ciclo', true),
    (10, 'X Ciclo', true)
ON CONFLICT DO NOTHING;

-- FACULTY (facultades)
INSERT INTO faculty (name, is_active) VALUES 
    ('Facultad de Ingeniería', true),
    ('Facultad de Medicina', true),
    ('Facultad de Derecho', true),
    ('Facultad de Ciencias', true),
    ('Facultad de Educación', true)
ON CONFLICT DO NOTHING;

-- PROFESSIONAL SCHOOL (escuelas profesionales)
INSERT INTO professional_school (name, id_faculty, is_active) VALUES 
    ('Ingeniería de Sistemas', 1, true),
    ('Ingeniería Civil', 1, true),
    ('Ingeniería Electrónica', 1, true),
    ('Medicina Humana', 2, true),
    ('Enfermería', 2, true),
    ('Derecho', 3, true),
    ('Ciencias Biológicas', 4, true),
    ('Educación Inicial', 5, true),
    ('Educación Primaria', 5, true)
ON CONFLICT DO NOTHING;

-- PLAN (planes de estudio)
INSERT INTO plan (name, id_professional_school, start_date, is_active) VALUES 
    ('Plan 2020 - Ingeniería de Sistemas', 1, '2020-01-01', true),
    ('Plan 2021 - Ingeniería Civil', 2, '2021-01-01', true),
    ('Plan 2019 - Medicina Humana', 4, '2019-01-01', true),
    ('Plan 2022 - Derecho', 6, '2022-01-01', true),
    ('Plan 2020 - Ciencias Biológicas', 7, '2020-01-01', true)
ON CONFLICT DO NOTHING;

-- ACADEMIC CATALOG (catálogo académico)
INSERT INTO academic_catalog (name, description, is_active) VALUES 
    ('Matemáticas I', 'Curso de matemáticas básicas', true),
    ('Física I', 'Introducción a la física', true),
    ('Química General', 'Fundamentos de química', true),
    ('Programación I', 'Introducción a la programación', true),
    ('Base de Datos', 'Fundamentos de bases de datos', true),
    ('Algoritmos', 'Diseño y análisis de algoritmos', true),
    ('Estadística', 'Estadística aplicada', true),
    ('Comunicación', 'Habilidades comunicativas', true),
    ('Ética Profesional', 'Ética en la ingeniería', true),
    ('Gestión de Proyectos', 'Introducción a la gestión de proyectos', true)
ON CONFLICT DO NOTHING;

-- TEACHERS (docentes)
INSERT INTO teacher (document_number, names, last_name, email, phone, is_active) VALUES 
    ('12345678', 'Juan Carlos', 'García López', 'juan.garcia@upeu.edu.pe', '+51987654321', true),
    ('23456789', 'María Elena', 'Rodríguez Pérez', 'maria.rodriguez@upeu.edu.pe', '+51976543210', true),
    ('34567890', 'Pedro Antonio', 'Martínez Silva', 'pedro.martinez@upeu.edu.pe', '+51965432109', true),
    ('45678901', 'Ana Sofía', 'López Torres', 'ana.lopez@upeu.edu.pe', '+51954321098', true),
    ('56789012', 'Carlos Eduardo', 'Fernández Ruiz', 'carlos.fernandez@upeu.edu.pe', '+51943210987', true),
    ('67890123', 'Laura Isabel', 'Vega Mendoza', 'laura.vega@upeu.edu.pe', '+51932109876', true),
    ('78901234', 'Roberto Carlos', 'Chávez Díaz', 'roberto.chavez@upeu.edu.pe', '+51921098765', true),
    ('89012345', 'Carmen Rosa', 'Flores Romero', 'carmen.flores@upeu.edu.pe', '+51910987654', true)
ON CONFLICT DO NOTHING;

-- GROUPS (grupos/secciones)
INSERT INTO groups (name, capacity, id_cycle, id_professional_school, is_active) VALUES 
    ('A', 30, 1, 1, true),
    ('B', 30, 1, 1, true),
    ('A', 35, 2, 1, true),
    ('B', 35, 2, 1, true),
    ('A', 40, 3, 2, true),
    ('A', 25, 1, 4, true),
    ('B', 25, 1, 4, true),
    ('A', 30, 2, 6, true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- MÓDULO: INVENTORY - Datos de recursos
-- -----------------------------------------------------------------------------

-- RESOURCE TYPE (tipos de recurso)
INSERT INTO resource_type (name, is_active) VALUES 
    ('Equipo de Cómputo', true),
    ('Mobiliario', true),
    ('Equipo de Audio', true),
    ('Equipo de Video', true),
    ('Impresora', true),
    ('Proyector', true),
    ('Escáner', true),
    ('Router', true),
    ('Switch', true),
    ('Servidor', true)
ON CONFLICT DO NOTHING;

-- CATEGORY RESOURCE (categorías de recurso)
INSERT INTO category_resource (name, is_active) VALUES 
    ('Tecnología', true),
    ('Muebles', true),
    ('Audiovisual', true),
    ('Redes', true),
    ('Seguridad', true),
    ('Limpieza', true),
    ('Oficina', true),
    ('Laboratorio', true)
ON CONFLICT DO NOTHING;

-- RESOURCES (recursos)
INSERT INTO resource (name, description, serial_number, barcode, id_category_resource, id_resource_type, id_academic_space, is_active) VALUES 
    ('Laptop Dell XPS 15', 'Computadora portátil de alta gama', 'DELL-XPS-001', 'BC-001', 1, 1, 1, true),
    ('Laptop HP Pavilion', 'Computadora portátil media gama', 'HP-PAV-002', 'BC-002', 1, 1, 1, true),
    ('Desktop Lenovo ThinkCentre', 'Computadora de escritorio', 'LEN-TC-003', 'BC-003', 1, 1, 2, true),
    ('Monitor Samsung 24"', 'Monitor LED 24 pulgadas', 'SAM-M24-004', 'BC-004', 1, 1, 1, true),
    ('Proyector Epson', 'Proyector Full HD', 'EPS-PRO-005', 'BC-005', 3, 6, 1, true),
    ('Proyector BenQ', 'Proyector HD', 'BENQ-PRO-006', 'BC-006', 3, 6, 3, true),
    ('Impresora HP LaserJet', 'Impresora láser monocromática', 'HP-LJ-007', 'BC-007', 1, 5, 1, true),
    ('Impresora Canon Multifuncional', 'Impresora/scanner/copiadora', 'CAN-MF-008', 'BC-008', 1, 5, 2, true),
    ('Escáner Epson', 'Escáner de documentos', 'EPS-SC-009', 'BC-009', 1, 7, 1, true),
    ('Router Cisco', 'Router empresarial', 'CIS-CO-010', 'BC-010', 4, 8, 1, true),
    ('Switch TP-Link 24 puertos', 'Switch gestionable', 'TP-SW-011', 'BC-011', 4, 9, 1, true),
    ('Servidor Dell PowerEdge', 'Servidor de archivos', 'DELL-PE-012', 'BC-012', 1, 10, 1, true),
    ('Escritorio de madera', 'Escritorio estándar 1.2m', 'MUE-ES-013', 'BC-013', 2, 2, 1, true),
    ('Silla ergonómica', 'Silla con respaldo', 'MUE-SI-014', 'BC-014', 2, 2, 1, true),
    ('Pizarra interactiva', 'Pizarra digital', 'SMART-PZ-015', 'BC-015', 3, 3, 1, true),
    ('Sistema de audio', 'Bocinas y amplificador', 'AUDIO-016', 'BC-016', 3, 3, 7, true),
    ('Cámara de seguridad', 'Cámara IP exterior', 'CAM-IP-017', 'BC-017', 5, 5, 1, true),
    ('Aspiradora industrial', 'Aspiradora de alta potencia', 'LIM-AS-018', 'BC-018', 6, 6, 1, true),
    ('Kit de limpieza', 'Kit completo de limpieza', 'LIM-KT-019', 'BC-019', 6, 6, 1, true),
    ('Telefóno IP', 'Teléfono VoIP', 'VOIP-TE-020', 'BC-020', 7, 7, 1, true)
ON CONFLICT DO NOTHING;

-- -----------------------------------------------------------------------------
-- MÓDULO: INCIDENT - Datos de incidentes
-- -----------------------------------------------------------------------------

-- SEVERITY (severidades de incidente)
INSERT INTO severity (name, is_active) VALUES 
    ('Crítico', true),
    ('Alto', true),
    ('Medio', true),
    ('Bajo', true)
ON CONFLICT DO NOTHING;

-- STATUS (estados de incidente)
INSERT INTO status (name, is_active) VALUES 
    ('Reportado', true),
    ('En Evaluación', true),
    ('En Proceso', true),
    ('Resuelto', true),
    ('Cerrado', true),
    ('Rechazado', true)
ON CONFLICT DO NOTHING;

-- INCIDENTS (incidentes de ejemplo)
INSERT INTO incident (title, description, id_academic_space, id_severity, id_status, reported_at, is_active) VALUES 
    ('Proyector no enciende', 'El proyector del Aula 101 no enciende al conectar la laptop', 1, 3, 1, CURRENT_TIMESTAMP, true),
    ('Computadora lenta', 'La laptop Dell XPS 15 funciona muy lentamente', 1, 4, 2, CURRENT_TIMESTAMP, true),
    ('Silla dañada', 'Una silla tiene una pata suelta', 2, 4, 1, CURRENT_TIMESTAMP, true),
    ('Fuga de agua', 'Hay una fuga de agua en el baño del piso 2', 5, 2, 3, CURRENT_TIMESTAMP, true),
    ('Cámara de seguridad fuera de línea', 'La cámara del edificio principal no responde', 1, 2, 2, CURRENT_TIMESTAMP, true),
    ('Impresora atascada', 'La impresora tiene un atasco de papel recurrente', 7, 4, 1, CURRENT_TIMESTAMP, true),
    ('Router sin conexión', 'El router del Laboratorio 001 no tiene internet', 5, 3, 3, CURRENT_TIMESTAMP, true),
    ('Pizarra interactiva dañada', 'La pizarra táctil no responde al toque', 3, 3, 4, CURRENT_TIMESTAMP, true)
ON CONFLICT DO NOTHING;

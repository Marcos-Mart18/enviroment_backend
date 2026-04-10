# Tabla de prioridad e importancia — Casos de prueba del backend

## Criterio de clasificación

- **Crítica**: seguridad, autenticación, autorización o integridad fuerte del sistema.
- **Alta**: operaciones núcleo del negocio y relaciones esenciales entre entidades.
- **Media**: consultas derivadas, filtros o validaciones importantes pero no bloqueantes del sistema completo.

## Tabla

| ID | Importancia | ¿Por qué importa? |
|---|---|---|
| BE-AUTH-001 | Crítica | Sin registro correcto no existe flujo inicial de acceso para nuevos usuarios. |
| BE-AUTH-002 | Crítica | Evita duplicidad de identidades y conflictos de autenticación. |
| BE-AUTH-003 | Crítica | El login es la puerta principal de entrada al sistema. |
| BE-AUTH-004 | Crítica | Verifica que el sistema no permita acceso con credenciales inválidas. |
| BE-AUTH-005 | Crítica | Garantiza continuidad de sesión sin romper la seguridad del token. |
| BE-AUTH-006 | Crítica | Impide reutilizar tokens inválidos o comprometidos. |
| BE-AUTH-007 | Crítica | Confirma que el cierre de sesión realmente invalida la sesión activa. |
| BE-AUTH-008 | Alta | Valida el acceso correcto a recursos protegidos con JWT. |
| BE-AUTH-009 | Crítica | Verifica que no exista fuga de datos por endpoints sin protección. |
| BE-PROFILE-010 | Alta | El perfil de usuario es base para otros flujos del sistema. |
| BE-PROFILE-011 | Alta | Protege la unicidad del correo y evita inconsistencias de identidad. |
| BE-PROFILE-012 | Media | Asegura que los filtros por estado respondan correctamente. |
| BE-PROFILE-013 | Alta | Validar consulta por ID evita errores en integraciones y detalle de usuario. |
| BE-PROFILE-014 | Alta | Garantiza mantenimiento correcto de datos personales. |
| BE-PROFILE-015 | Alta | La desactivación lógica impacta permisos y visibilidad operativa. |
| BE-PROFILE-016 | Alta | La eliminación física debe controlarse para no dejar datos huérfanos. |
| BE-COURSE-017 | Alta | El catálogo académico es referencia para grupos y estructura académica. |
| BE-COURSE-018 | Media | Confirma que la consulta individual del catálogo funcione correctamente. |
| BE-COURSE-019 | Alta | El curso es entidad central del dominio académico. |
| BE-COURSE-020 | Alta | Un grupo mal relacionado rompe la estructura académica posterior. |
| BE-COURSE-021 | Alta | Verifica el contrato vigente y evita integraciones rotas por payload antiguo. |
| BE-COURSE-022 | Alta | Sin docentes válidos no puede existir asignación académica coherente. |
| BE-COURSE-023 | Crítica | La asignación docente-grupo es clave para carga académica y horarios. |
| BE-COURSE-024 | Media | Permite validar consultas compuestas usadas por integraciones y seguimiento. |
| BE-SCHEDULE-025 | Alta | El tipo de asignación es dato maestro para horarios y distribución académica. |
| BE-SCHEDULE-026 | Alta | Evita catálogos duplicados que dañan consistencia funcional. |
| BE-SCHEDULE-027 | Alta | El tipo de hora es base para modelar horarios correctamente. |
| BE-SCHEDULE-028 | Alta | Los días de semana son esenciales para planificar horarios válidos. |
| BE-SCHEDULE-029 | Crítica | El horario es uno de los núcleos principales del sistema. |
| BE-SCHEDULE-030 | Alta | Evita registrar horarios inválidos que rompan planificación y reportes. |
| BE-SCHEDULE-031 | Crítica | La asignación de horario conecta calendario, persona y actividad académica. |
| BE-INC-032 | Alta | La severidad clasifica incidentes y afecta priorización operativa. |
| BE-INC-033 | Alta | Evita duplicar catálogos y degradar la clasificación de incidentes. |
| BE-INC-034 | Alta | El estado del incidente es necesario para seguimiento y resolución. |
| BE-INC-035 | Alta | Registrar incidentes correctamente es central para la trazabilidad del módulo. |
| BE-INC-036 | Crítica | Protege la integridad referencial del incidente y evita datos corruptos. |
| BE-INC-037 | Alta | El adjunto es evidencia operativa importante para la gestión del incidente. |
| BE-INC-038 | Media | Controla restricciones técnicas de carga y estabilidad del servicio. |
| BE-ENV-039 | Alta | El edificio es estructura base para pisos y ambientes. |
| BE-ENV-040 | Media | Verifica navegación y consulta jerárquica del dominio de ambientes. |
| BE-ENV-041 | Alta | Un piso mal vinculado rompe la organización física de los ambientes. |
| BE-ENV-042 | Alta | Los estados son catálogos clave para disponibilidad y operación. |
| BE-ENV-043 | Alta | El tipo de ambiente permite clasificar correctamente los espacios académicos. |
| BE-ENV-044 | Crítica | El ambiente académico es entidad central para horarios y asignaciones. |
| BE-INV-045 | Alta | La categoría de recurso organiza inventario y reglas de uso. |
| BE-INV-046 | Media | Valida filtros activos que afectan pantallas y consumo de catálogos. |
| BE-INV-047 | Alta | El tipo de recurso es base de clasificación del inventario. |
| BE-INV-048 | Media | Asegura que los listados activos no expongan tipos inactivos. |
| BE-INV-049 | Alta | El alta de recursos es esencial para disponibilidad operativa real. |
| BE-INV-050 | Crítica | Asignar recursos a ambientes impacta directamente la gestión de espacios y uso físico. |

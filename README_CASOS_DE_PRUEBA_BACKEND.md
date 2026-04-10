# README — 50 Casos de Prueba Posibles del Backend

## 1. Propósito

Este documento reúne **50 casos de prueba posibles del backend** del proyecto **Gestión de Ambientes y Horarios**.

Se construyó usando la documentación y los endpoints reales identificados en los microservicios del proyecto. Cada caso sigue estas reglas:

- prueba **una sola cosa**,
- tiene un **propósito exacto**,
- está escrito en lenguaje **claro y breve**,
- es **independiente**,
- y puede ejecutarse de forma **repetible**.

## 2. Alcance

Los casos cubren estos dominios del backend:

- Autenticación y usuarios
- Perfiles de usuario
- Gestión académica y cursos
- Horarios
- Incidentes
- Ambientes
- Inventario y asignación de recursos

## 2.1 Estado de migración al monolito

- El monolito `gestion-ambientes` ahora contiene la **estructura interna** para los siete contextos. El
  código de **Auth** ya reside dentro del monolito; los demás siguen en sus microservicios hasta completar cada etapa (ver README principal).
- El flag `legacy-feign.enabled` **debe permanecer en `true`** mientras existan consumidores/ proveedores externos.
- Cuando un contexto se marque como “INTEGRADO” en la tabla de README, sus endpoints se servirán desde el monolito; de lo contrario, siguen proviniendo del microservicio original. Auth ya aparece como “Integrado”.
- Esta guía de casos puede ejecutarse contra cualquiera de los dos modos (distribuido o monolito). Documentá en tus reportes contra qué modo probaste.

## 3. Estructura mínima usada

Cada caso está resumido con:

- **ID**
- **Microservicio**
- **Endpoint / acción**
- **Objetivo exacto**
- **Resultado esperado**

---

## 4. Casos de prueba

### A. Microservicio de autenticación y usuarios

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-AUTH-001 | `POST /api/auth/register` | Verificar que se registre un usuario con datos válidos. | El usuario se crea y el sistema devuelve tokens válidos. |
| BE-AUTH-002 | `POST /api/auth/register` | Verificar que no se permita registrar un nombre de usuario duplicado. | El sistema rechaza la operación con error de conflicto. |
| BE-AUTH-003 | `POST /api/auth/login` | Verificar que un usuario pueda iniciar sesión con credenciales correctas. | El sistema autentica y devuelve access token y refresh token. |
| BE-AUTH-004 | `POST /api/auth/login` | Verificar que se rechace el login con contraseña incorrecta. | El sistema responde con error de autenticación. |
| BE-AUTH-005 | `POST /api/auth/refresh-token` | Verificar que un refresh token válido genere un nuevo access token. | El sistema devuelve nuevos tokens vigentes. |
| BE-AUTH-006 | `POST /api/auth/refresh-token` | Verificar que se rechace un refresh token inválido o revocado. | El sistema responde con error y no genera nuevos tokens. |
| BE-AUTH-007 | `POST /api/auth/logout` | Verificar que el logout invalide correctamente el refresh token. | El sistema confirma cierre de sesión y el token deja de ser reutilizable. |
| BE-AUTH-008 | `GET /api/auth/me` | Verificar que un usuario autenticado con JWT válido pueda consultar su propia información. | El sistema devuelve únicamente los datos del usuario autenticado. |
| BE-AUTH-009 | `GET /api/auth/me` | Verificar que no se permita consultar la información propia sin JWT. | El sistema bloquea el acceso por falta de autenticación. |

### B. Microservicio de perfiles de usuario

**Nota:** En esta sección, **perfil de usuario** se refiere a la ficha personal del usuario (nombre, correo, teléfono, foto, etc.), no a la cuenta de autenticación usada para login y roles.

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-PROFILE-010 | `POST /api/v1/user-profiles` | Verificar que se cree un perfil de usuario cuando se envían campos obligatorios y formatos válidos. | El sistema registra el perfil y devuelve la información creada con respuesta exitosa. |
| BE-PROFILE-011 | `POST /api/v1/user-profiles` | Verificar que no se permita registrar dos perfiles con el mismo correo. | El sistema rechaza la creación por email duplicado. |
| BE-PROFILE-012 | `GET /api/v1/user-profiles/active` | Verificar que el listado de perfiles activos muestre solo registros activos. | La respuesta contiene únicamente perfiles activos. |
| BE-PROFILE-013 | `GET /api/v1/user-profiles/{id}` | Verificar que se obtenga un perfil existente por ID. | El sistema devuelve el perfil solicitado. |
| BE-PROFILE-014 | `PUT /api/v1/user-profiles/{id}` | Verificar que se actualice un perfil existente con datos válidos. | El perfil queda actualizado con la nueva información. |
| BE-PROFILE-015 | `PATCH /api/v1/user-profiles/{id}/deactivate` | Verificar que se desactive lógicamente un perfil. | El perfil cambia a estado inactivo. |
| BE-PROFILE-016 | `DELETE /api/v1/user-profiles/{id}` | Verificar que se elimine físicamente un perfil existente. | El perfil deja de estar disponible para consultas posteriores. |

### C. Microservicio de gestión académica y cursos

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-COURSE-017 | `POST /academic-catalog/v1/api` | Verificar que se cree un registro válido de catálogo académico. | El catálogo se registra correctamente. |
| BE-COURSE-018 | `GET /academic-catalog/v1/api/{id}` | Verificar que se consulte un registro existente de catálogo académico por ID. | El sistema devuelve el registro solicitado. |
| BE-COURSE-019 | `POST /course/v1/api` | Verificar que se cree un curso válido. | El curso se registra correctamente. |
| BE-COURSE-020 | `POST /group/v1/api` | Verificar que se cree un grupo usando `idCatalogoAcademico` e `idCurso` válidos. | El grupo se registra y queda relacionado con catálogo y curso. |
| BE-COURSE-021 | `POST /group/v1/api` | Verificar que se rechace el contrato antiguo que envía nombres del catálogo en vez de `idCatalogoAcademico`. | El sistema devuelve error de solicitud inválida. |
| BE-COURSE-022 | `POST /teacher/v1/api` | Verificar que se cree un docente con datos válidos. | El docente se registra correctamente. |
| BE-COURSE-023 | `POST /course-assignment/v1/api` | Verificar que se cree una asignación válida entre docente y grupo. | La asignación se registra correctamente. |
| BE-COURSE-024 | `GET /course-assignment/v1/api/teacher/{teacherId}/group/{groupId}` | Verificar que se consulte correctamente una asignación existente por docente y grupo. | El sistema devuelve la asignación correspondiente. |

### D. Microservicio de horarios

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-SCHEDULE-025 | `POST /api/v1/type-assignments` | Verificar que se cree un tipo de asignación válido. | El tipo de asignación se registra correctamente. |
| BE-SCHEDULE-026 | `POST /api/v1/type-assignments` | Verificar que no se permita crear dos tipos de asignación con el mismo nombre. | El sistema rechaza el duplicado. |
| BE-SCHEDULE-027 | `POST /api/v1/type-hours` | Verificar que se cree un tipo de hora válido. | El tipo de hora se registra correctamente. |
| BE-SCHEDULE-028 | `POST /api/v1/week-days` | Verificar que se cree un día de semana válido. | El día de semana se registra correctamente. |
| BE-SCHEDULE-029 | `POST /api/v1/schedules` | Verificar que se cree un horario con horas y relaciones válidas. | El horario se registra correctamente. |
| BE-SCHEDULE-030 | `POST /api/v1/schedules` | Verificar que se rechace un horario con formato de hora inválido. | El sistema responde con error de validación. |
| BE-SCHEDULE-031 | `POST /api/v1/schedule-assignments` | Verificar que se cree una asignación de horario con referencias válidas. | La asignación de horario se registra correctamente. |

### E. Microservicio de incidentes

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-INC-032 | `POST /api/v1/severities` | Verificar que se cree una severidad válida. | La severidad se registra correctamente. |
| BE-INC-033 | `POST /api/v1/severities` | Verificar que no se permita crear una severidad duplicada. | El sistema rechaza la creación por unicidad. |
| BE-INC-034 | `POST /api/v1/statuses` | Verificar que se cree un estado válido para incidentes. | El estado se registra correctamente. |
| BE-INC-035 | `POST /api/v1/incidents` | Verificar que se cree un incidente con datos válidos. | El incidente se registra correctamente. |
| BE-INC-036 | `POST /api/v1/incidents` | Verificar que se rechace un incidente con severidad o estado inexistente. | El sistema responde con error de validación de relaciones. |
| BE-INC-037 | `POST /api/v1/attachments` | Verificar que se suba un adjunto válido para un incidente existente. | El archivo se almacena y el sistema devuelve su URL. |
| BE-INC-038 | `POST /api/v1/attachments` | Verificar que se rechace un archivo que supere el tamaño máximo permitido. | El sistema bloquea la carga y devuelve error de validación. |

### F. Microservicio de ambientes

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-ENV-039 | `POST /v1/api/building` | Verificar que se cree un edificio cuando se envían name e isActive. | El edificio se registra correctamente. |
| BE-ENV-040 | `GET /v1/api/building/{id}/floors` | Verificar que se obtengan los pisos de un edificio existente. | El sistema devuelve la lista de pisos del edificio. |
| BE-ENV-041 | `POST /v1/api/floor` | Verificar que se cree un piso vinculado a un edificio existente. | El piso se registra con relación válida al edificio. |
| BE-ENV-042 | `POST /v1/api/state` | Verificar que se cree un estado cuando se envían name e isActive. | El estado se registra correctamente. |
| BE-ENV-043 | `POST /v1/api/type-academic-space` | Verificar que se cree un tipo de ambiente académico cuando se envían name e isActive. | El tipo de ambiente se registra correctamente. |
| BE-ENV-044 | `POST /v1/api/academic-space` | Verificar que se cree un ambiente académico con referencias válidas a tipo, edificio y piso. | El ambiente académico se registra correctamente. |

### G. Microservicio de inventario y asignación de recursos

| ID | Endpoint / acción | Objetivo exacto | Resultado esperado |
|---|---|---|---|
| BE-INV-045 | `POST /category-resources` | Verificar que se cree una categoría de recurso válida. | La categoría se registra correctamente. |
| BE-INV-046 | `GET /category-resources/active` | Verificar que el listado activo de categorías muestre solo categorías activas. | La respuesta contiene únicamente categorías activas. |
| BE-INV-047 | `POST /resource-types` | Verificar que se cree un tipo de recurso válido. | El tipo de recurso se registra correctamente. |
| BE-INV-048 | `GET /resource-types/active` | Verificar que el listado activo de tipos de recurso muestre solo registros activos. | La respuesta contiene únicamente tipos de recurso activos. |
| BE-INV-049 | `POST /resources` | Verificar que se cree un recurso mediante `multipart/form-data` con datos válidos. | El recurso se registra correctamente. |
| BE-INV-050 | `POST /resource-assignments` | Verificar que se asigne correctamente un recurso a un ambiente académico existente. | La asignación se registra correctamente. |

---

## 5. Recomendaciones de uso

- Empezar por los casos de **seguridad**, **autenticación** e **integridad de relaciones**.
- Después cubrir los casos CRUD del núcleo de negocio.
- Finalmente ejecutar listados activos, consultas derivadas y filtros.

## 6. Fuentes reales usadas

Este documento fue armado a partir de archivos reales del backend:

- `Backend/MICROSERVICES-ARCHITECTURE.md`
- `Backend/gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/auth/**`
- `Backend/gestion-ambientes/src/main/resources/modules/auth/application.yml`
- `Backend/microservice_user/README_MS_USER.md`
- `Backend/microservice_schedule/README.md`
- `Backend/microservice-course-management/README.md`
- `Backend/microservice_incident/README.md`
- `Backend/microservice-enviroment/src/main/java/.../AcademicSpaceAdapter.java`
- `Backend/microservice-enviroment/src/main/java/.../BuildingRestAdapter.java`
- `Backend/microservice-enviroment/src/main/java/.../FloorRestAdapter.java`
- `Backend/microservice-enviroment/src/main/java/.../StateRestAdapter.java`
- `Backend/microservice-enviroment/src/main/java/.../TypeAcademicSpaceAdapter.java`
- `Backend/2microservice_inventory/src/main/java/.../CategoryResourceRestAdapter.java`
- `Backend/2microservice_inventory/src/main/java/.../ResourceTypeRestAdapter.java`
- `Backend/2microservice_inventory/src/main/java/.../ResourceRestAdapter.java`
- `Backend/2microservice_inventory/src/main/java/.../ResourceAssignmentRestAdapter.java`

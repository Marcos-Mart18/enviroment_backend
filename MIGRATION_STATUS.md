# Migración a Monolito: Gestión de Ambientes y Horarios

## Resumen del Proyecto

Este proyecto es un **monolito modular** usando Arquitectura Hexagonal con Java/Spring Boot.

### Estado Actual - COMPLETADO ✅

| Módulo | Microservicio Original | Estado |
|--------|----------------------|--------|
| Auth | `microservice_auth` | ✅ Migrado |
| User | `microservice_user` | ✅ Migrado |
| Course | `microservice-course-management` | ✅ Migrado |
| Schedule | `microservice_schedule` | ✅ Migrado |
| Environment | `microservice-enviroment` | ✅ Migrado |
| Inventory | `2microservice_inventory` | ✅ Migrado |
| Incident | `microservice_incident` | ✅ Migrado |

---

## Arquitectura Actual

```
gestion-ambientes/
├── src/main/java/pe/edu/upeu/gestionambientes/
│   ├── GestionAmbientesApplication.java    # Punto de entrada único
│   ├── modules/
│   │   ├── auth/                           # ✅ Migrado
│   │   ├── user/                           # ✅ Migrado
│   │   ├── course/                         # ✅ Migrado
│   │   ├── schedule/                       # ✅ Migrado (con campos enterprise)
│   │   ├── environment/                    # ✅ Migrado
│   │   ├── inventory/                       # ✅ Migrado
│   │   └── incident/                        # ✅ Migrado
│   └── shared/
├── src/main/resources/
│   ├── application.yml                     # Config principal
│   └── db/migration/                        # Flyway migrations
└── pom.xml
```

---

## Características Enterprise Implementadas

### Schedule Module (Campos Enterprise)

El módulo de Scheduling incluye funcionalidades avanzadas para Continuous Planning:

| Campo | Tabla | Descripción |
|-------|-------|-------------|
| `is_locked` | `schedule` | Bloquea clases para que no se muevan automáticamente |
| `status` | `schedule` | Borrador / Publicado / Archivado |
| `id_course_assignment` | `schedule` | Relación 1 a N para cursos spliteables |
| `preferred_shift` | `groups` | Turno del grupo (MAÑANA/TARDE/NOCHE) |
| `is_heavy` | `courses` | Carga cognitiva pesada |

### Tablas Principales

- **faculty_policies** - Políticas de disponibilidad docente
- **teacher_availability** - Disponibilidad individual de docentes
- **course_assignment** - Asignación de cursos a docentes
- **faculty_work_days** - Días laborables por docente

---

## Módulos Implementados

### Schedule Module

**Ubicación:** `gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/schedule/`

**Entidades:**
- Schedule (con campos enterprise: is_locked, status, id_course_assignment)
- FacultyPolicy
- TeacherAvailability
- CourseAssignment
- FacultyWorkDay
- TypeAssignment, TypeHour, WeekDay (catálogos)

**CRUDs implementados:**
- Faculty Policies CRUD
- Teacher Availability CRUD
- Course Assignment CRUD
- Faculty Work Days CRUD
- Schedule Management (Frontend Angular)

### Course Module

**Ubicación:** `gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/course/`

**Entidades:**
- Course (con campo is_heavy)
- Group (con campo preferred_shift)
- Teacher
- AcademicCatalog
- CourseAssignment

### Environment Module

**Ubicación:** `gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/environment/`

**Entidades:**
- Building, Floor, State
- TypeAcademicSpace
- AcademicSpace

### Inventory Module

**Ubicación:** `gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/inventory/`

**Entidades:**
- Resource, ResourceType
- CategoryResource
- ResourceAssignment
- State

### Incident Module

**Ubicación:** `gestion-ambientes/src/main/java/pe/edu/upeu/gestionambientes/modules/incident/`

**Entidades:**
- Incident, IncidentAttachment
- Severity, Status

---

## Base de Datos

### PostgreSQL

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/gestion_ambientes_db
    username: postgres
    password: postgres
```

### Flyway Migrations

Todas las migraciones en: `src/main/resources/db/migration/`

- `auth/` - Autenticación
- `users/` - Usuarios
- `course/` - Gestión académica
- `schedule/` - Horarios (incluye V8 con campos enterprise)
- `environment/` - Ambientes físicos
- `inventory/` - Inventario
- `incident/` - Incidencias

### Schema Oficial

El archivo `bd.sql` en el raíz del proyecto contiene el schema completo con todos los campos enterprise.

---

## Configuración

- **Puerto:** 8088
- **Framework:** Spring Boot 3.x
- **Arquitectura:** Hexagonal (Ports & Adapters)
- **Base de datos:** PostgreSQL con Flyway

---

## Comandos Útiles

```bash
# Compilar el monolito
cd Backend/gestion-ambientes
mvn compile

# Ejecutar la aplicación
mvn spring-boot:run

# Ver estructura del proyecto
find src/main/java -name "*.java" | wc -l

# Limpiar y recompilar
mvn clean compile
```

---

## Documentación Relacionada

- `bd.sql` - Schema completo de la base de datos
- `README-SCHEDULER.md` - Documentación del motor de scheduling (Rust)
- `README.md` - Documentación principal

---

## Estado: COMPLETADO ✅

**Última actualización:** Abril 2026
**Módulos migrados:** Todos (Auth, User, Course, Schedule, Environment, Inventory, Incident)

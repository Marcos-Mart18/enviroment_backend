# TODO: Pendientes del Proyecto

## Estado: COMPLETADO ✅

La migración del monolito está **completada**. Todos los módulos están migrados y funcionando.

---

## Notas para Desarrollo Futuro

### Refactorización de Catálogos a Enums (Opcional)

Los siguientes catálogos podrían refactorizarse a Enums si se desea reducir la complejidad:

| Entidad | Valores | Acción sugerida |
|---------|---------|----------------|
| TypeAssignment | Presencial, Virtual, Híbrida | Enum |
| TypeHour | Teórica, Práctica, Laboratorio | Enum |
| WeekDay | Lunes a Domingo | Enum |
| Severity | Low, Medium, High, Critical | Enum (Incident) |

**Nota:** Esta refactorización es opcional. Los catálogos como tablas funcionan correctamente.

---

## Campos Enterprise del Schedule

Los siguientes campos están implementados en el módulo Schedule:

| Campo | Tabla | Descripción |
|-------|-------|-------------|
| `is_locked` | schedule | Bloquea clases |
| `status` | schedule | Borrador/Publicado/Archivado |
| `id_course_assignment` | schedule | Relación 1:N para cursos spliteables |
| `preferred_shift` | groups | Turno (MAÑANA/TARDE/NOCHE) |
| `is_heavy` | courses | Carga cognitiva pesada |

---

## Archivos de Referencia

- `bd.sql` - Schema oficial de la base de datos
- `MIGRATION_STATUS.md` - Estado de la migración
- `README-SCHEDULER.md` - Documentación del motor Rust (pendiente)

---

**Última actualización:** Abril 2026

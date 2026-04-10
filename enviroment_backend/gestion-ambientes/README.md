# Gestión de Ambientes (Monolito)

# `gestion-ambientes` es el nuevo entry point único de Spring Boot que importa
todos los módulos existentes **sin** borrar sus bootstraps individuales.
This repo is in a static-only phase, so the wiring lives here for review while
the legacy distributed topology stays runnable for rollback.

## Structure

| Path | Purpose |
|------|---------|
| `GestionAmbientesApplication.java` | Declares the opt-in `monolith-static` profile and escanea cada paquete de módulo existente. |
| `config/GestionAmbientesModuleConfig.java` | Importa todas las clases `{Context}ModuleConfig` más la configuración de datasources compartidos. |
| `config/modules/*ModuleConfig.java` | Wrappers de component-scan para Auth, User, Course, Schedule, Inventory, Incident y Environment. |
| `config/GestionAmbientesDataSourceConfig.java` | Expone beans `HikariDataSource` nombrados (`authDataSource`, `userDataSource`, etc.) con credenciales TODO. |
| `src/main/resources/application-monolith.yml` | Centralized placeholder properties activated via `monolith-static`. |

## Configuration Notes

- `monolith.enabled` sigue `false` por defecto (definido en el `pom` padre).
- `legacy-feign.enabled` permanece `true` hasta reemplazar los HTTP clients por
  clients; the property is surfaced inside `application-monolith.yml`.
- Las credenciales/URLs están en `TODO_*` y se tienen que copiar desde los
  microservicios antes de habilitar este perfil.

## Next Steps

1. Completar cada fachada dentro de `src/main/java/.../contracts` con sus
   implementaciones concretas y cablearlas vía los configs de módulo.
2. Replace Feign clients with the new interfaces while keeping profile-guarded
   adapters for rollback.
3. Copy final datasource credentials + pool sizes into `application-monolith.yml`
   once DBAs sign off.
4. Document the Gateway/Eureka replacements and endpoint matrix inside the root
   `README.md` before attempting any runtime validation.

> **Reminder**: No corras `mvn spring-boot:run` ni otros empaquetados en esta
> fase. Todo es sólo para revisión arquitectónica.

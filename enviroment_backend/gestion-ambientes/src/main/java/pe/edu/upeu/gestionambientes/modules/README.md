# Gestión de módulos internos

Este directorio agrupa cada **bounded context** del monolito bajo
`pe.edu.upeu.gestionambientes.modules.<contexto>`. Todos comparten la misma
estructura hexagonal:

```
modules/<contexto>/
├── domain/         # Entidades + puertos (sin dependencias de Spring)
├── application/    # Casos de uso / servicios que orquestan puertos
├── infrastructure/ # Adaptadores (REST, persistencia, mensajería, etc.)
├── config/         # Beans y wiring específico del contexto
└── migration/      # Helpers o conversores de datos puntuales
```

Contextos disponibles inicialmente:

- `auth`
- `user`
- `course`
- `schedule`
- `incident`
- `environment`
- `inventory`
- `shared` (contratos/utilidades comunes)

Cada contexto tendrá también un set de propiedades en
`src/main/resources/modules/<contexto>/application.yml` y migraciones Flyway en
`src/main/resources/db/migration/<schema>/`. Durante la migración se copiarán
los recursos originales de cada microservicio a estas rutas.

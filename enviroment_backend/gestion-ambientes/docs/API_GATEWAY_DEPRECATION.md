# API Gateway - Monolith Replacement Plan

## Rutas del API Gateway Original

| Ruta Original | Servicio | Nueva Ruta Monolito |
|--------------|----------|-------------------|
| `/microservice-auth/api/auth/**` | Auth | `/api/auth/**` |
| `/api/users/**` | User | `/api/users/**` |
| `/courses/**` | Course | `/api/courses/**` |
| `/schedules/**` | Schedule | `/api/schedules/**` |
| `/api/inventory/**` | Inventory | `/api/inventory/**` |
| `/incidents/**` | Incident | `/api/incidents/**` |
| `/environments/**` | Environment | `/api/environments/**` |

## Configuración CORS (Replicada)

```yaml
allowedOrigins:
  - http://localhost:4200
allowedMethods:
  - GET, POST, PUT, DELETE, PATCH, OPTIONS
allowedHeaders:
  - "*"
exposedHeaders:
  - Authorization
allowCredentials: true
```

## Plan de Desmantelamiento

### Fase 1: Coexistencia
- El monolito corre en puerto 8088
- El API Gateway sigue corriendo en puerto 8080
- Frontend apunta a Gateway (8080)
- gradually cambiar endpoints de frontend a monolito

### Fase 2: Switchover
- Cambiar frontend para apuntar directamente al monolito (8088)
- Monitorear tráfico
- Mantener Gateway corriendo por si hay rollback

### Fase 3: Descomisionar
- Apagar API Gateway
- Apagar Eureka Server
- Eliminar microservicios legacy (después de backup completo)
- Eliminar configuración de perfil `microservices`

## Endpoints por Dominio

### Auth (Puerto: 8088, Path: /api/auth)
```
POST   /api/auth/login
POST   /api/auth/register
POST   /api/auth/refresh
POST   /api/auth/logout
GET    /api/auth/profile
PUT    /api/auth/profile
POST   /api/auth/change-password
GET    /api/auth/users
GET    /api/auth/users/{id}
```

### User (Puerto: 8088, Path: /api/users)
```
GET    /api/users
GET    /api/users/{id}
POST   /api/users
PUT    /api/users/{id}
DELETE /api/users/{id}
GET    /api/users/profile/{profileId}
POST   /api/users/profile
PUT    /api/users/profile/{id}
DELETE /api/users/profile/{id}
```

### Course (Puerto: 8088, Path: /api/courses)
```
GET    /api/courses
GET    /api/courses/{id}
POST   /api/courses
PUT    /api/courses/{id}
DELETE /api/courses/{id}
GET    /api/courses/code/{code}
```

### Schedule (Puerto: 8088, Path: /api/schedules)
```
GET    /api/schedules
GET    /api/schedules/{id}
POST   /api/schedules
PUT    /api/schedules/{id}
DELETE /api/schedules/{id}
GET    /api/schedules/course/{courseId}
GET    /api/schedules/day/{day}
```

### Inventory (Puerto: 8088, Path: /api/inventory)
```
GET    /api/inventory/resources
GET    /api/inventory/resources/{id}
POST   /api/inventory/resources
PUT    /api/inventory/resources/{id}
DELETE /api/inventory/resources/{id}
GET    /api/inventory/resource-assignments
GET    /api/inventory/resource-assignments/{id}
POST   /api/inventory/resource-assignments
PUT    /api/inventory/resource-assignments/{id}
DELETE /api/inventory/resource-assignments/{id}
```

### Incident (Puerto: 8088, Path: /api/incidents)
```
GET    /api/incidents
GET    /api/incidents/{id}
POST   /api/incidents
PUT    /api/incidents/{id}
DELETE /api/incidents/{id}
GET    /api/incidents/external/{code}
GET    /api/incidents/{id}/attachments
POST   /api/incidents/{id}/attachments
```

### Environment (Puerto: 8088, Path: /api/environments)
```
GET    /api/environments/buildings
GET    /api/environments/buildings/{id}
POST   /api/environments/buildings
PUT    /api/environments/buildings/{id}
DELETE /api/environments/buildings/{id}
GET    /api/environments/floors
GET    /api/environments/floors/{id}
POST   /api/environments/floors
GET    /api/environments/spaces
GET    /api/environments/spaces/{id}
POST   /api/environments/spaces
PUT    /api/environments/spaces/{id}
DELETE /api/environments/spaces/{id}
```

## Configuración de Variables de Entorno

```bash
# Base de datos
export MONOLITH_DB_URL=jdbc:postgresql://localhost:5432/gestion_ambientes_db
export MONOLITH_DB_USER=postgres
export MONOLITH_DB_PASSWORD=postgres

# Puerto
export MONOLITH_PORT=8088

# Perfiles
export LEGACY_FEIGN_ENABLED=false

# Eureka (deshabilitar cuando ya no se use)
export EUREKA_ENABLED=false
```

## Checklist de Descomisionamiento

- [ ] Verificar todos los endpoints funcionan en monolito
- [ ] Actualizar configuración de frontend
- [ ] Deshabilitar Eureka client en monolito
- [ ] Apagar API Gateway
- [ ] Apagar Eureka Server
- [ ] Backup de bases de datos legacy
- [ ] Eliminar módulos microservice_* (opcional, mantener por si acaso)

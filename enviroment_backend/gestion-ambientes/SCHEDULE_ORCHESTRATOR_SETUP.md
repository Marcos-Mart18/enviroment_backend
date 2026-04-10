# Schedule Orchestrator Integration (Rust gRPC Engine)

## Overview

Este documento describe la integración entre el monolito Spring Boot (`gestion-ambientes`) y el motor de optimización de horarios escrito en Rust (`schedule_engine`).

**Arquitectura:**
- **Rust motor**: `localhost:50051` (gRPC server, stateless)
- **Java orquestador**: Spring Boot 3.4 (gRPC client)
- **Flujo**: Java hydra datos → envia FacultyBatchRequest → Rust resuelve → Java persiste resultados

---

## Paso 1: Compilar el Motor Rust

### Requisitos
- Rust 1.70+ (`rustup`)
- `cargo` (incluido con Rust)
- `protoc` (protocolo buffer compiler, instalable vía `apt`, `brew`, etc.)

### Compilación

```bash
cd /path/to/schedule_engine/
cargo build --release
```

### Ejecutar el Motor

```bash
cargo run --release
# O para ejecutable precompilado:
./target/release/schedule_engine
```

**Esperado:** Debería escuchar en `[::1]:50051` (loopback IPv6)

---

## Paso 2: Compilar el Monolito Java con gRPC

### Estructura de Archivos

El proyecto ahora incluye:

```
gestion-ambientes/
├── src/main/proto/
│   └── schedule.proto              # Contrato gRPC (sincronizado con Rust)
├── pom.xml                          # Actualizado con grpc-* y protobuf-maven-plugin
├── src/main/java/.../schedule/
│   ├── application/service/orchestrator/
│   │   └── ScheduleOrchestratorService.java
│   ├── infrastructure/adapter/
│   │   ├── grpc/
│   │   │   ├── client/
│   │   │   │   └── ScheduleOptimizerClient.java
│   │   │   └── mapper/
│   │   │       ├── ProtoTimeMapper.java
│   │   │       └── ScheduleProtoMapper.java
│   │   ├── in/rest/
│   │   │   ├── GenerateScheduleController.java
│   │   │   └── dto/orchestrator/
│   │   │       ├── GenerateScheduleRequestDTO.java
│   │   │       └── GenerateScheduleResponseDTO.java
│   │   └── out/orchestrator/
│   │       └── ScheduleOrchestratorRepositoryAdapter.java
│   └── domain/port/out/orchestrator/
│       └── ScheduleOrchestratorRepositoryPort.java
```

### Compilación Maven

```bash
cd /path/to/gestion-ambientes/
mvn clean compile
```

**Primera vez:** Maven descargará `protoc` automático y compilará `schedule.proto` a Java stubs.

Archivos generados (auto):
```
target/generated-sources/protobuf/
├── main/java/schedule/
│   ├── ScheduleOptimizer*.java
│   ├── FacultyBatchRequest*.java
│   ├── FacultyBatchResponse*.java
│   └── ... (todos los proto messages)
├── main/grpc/schedule/
│   └── ScheduleOptimizerGrpc.java   # Cliente gRPC
```

### Packaging y Ejecución

```bash
mvn package -DskipTests
java -jar target/gestion-ambientes-0.1.0-SNAPSHOT.jar
```

**Esperado:** Spring Boot inicia en puerto 8088, inicializa `ScheduleOptimizerClient` en `localhost:50051`.

---

## Paso 3: Invocar la API de Generación

### Endpoint

```http
POST /api/v1/schedule/generate
Content-Type: application/json

{
  "idProfessionalSchool": 1,
  "facultyName": "Facultad de Ingeniería"
}
```

### Ejemplo con cURL

```bash
curl -X POST http://localhost:8088/api/v1/schedule/generate \
  -H "Content-Type: application/json" \
  -d '{
    "idProfessionalSchool": 1,
    "facultyName": "Facultad de Ingeniería"
  }'
```

### Response

```json
{
  "success": true,
  "scheduled": 42,
  "conflicts": 3,
  "executionTimeMs": 1234,
  "collisionCount": 15,
  "unresolvedReasons": {
    "NO_CAPACITY_SPACE": 2,
    "TEACHER_COLLISION_MAX_RETRIES": 1
  },
  "message": "Schedule generated successfully"
}
```

---

## Paso 4: Configuración

### application.yml

```yaml
schedule:
  optimizer:
    host: ${SCHEDULE_OPTIMIZER_HOST:localhost}
    port: ${SCHEDULE_OPTIMIZER_PORT:50051}
```

### Variables de Entorno

```bash
export SCHEDULE_OPTIMIZER_HOST=localhost
export SCHEDULE_OPTIMIZER_PORT=50051
java -jar target/gestion-ambientes-0.1.0-SNAPSHOT.jar
```

---

## Troubleshooting

### Error: "Cannot connect to ScheduleOptimizer"

1. ¿Está el motor Rust ejecutándose?
   ```bash
   ps aux | grep schedule_engine
   ```

2. ¿Está escuchando en el puerto correcto?
   ```bash
   lsof -i :50051  # Unix/Mac
   netstat -an | grep 50051  # Windows
   ```

3. Verificar logs del motor Rust:
   ```bash
   RUST_LOG=debug cargo run --release
   ```

### Error: "gRPC status UNAVAILABLE"

- Reiniciar el motor Rust
- Verificar que protoc está instalado: `protoc --version`
- Limpiar y recompilar: `mvn clean compile`

### Error: "No unassigned courses found"

- Verificar que existen `CourseAssignment` con `is_assigned = false` en PostgreSQL
- Verificar que están asociados a la `FacultyPolicy` correcta

---

## Próximos Pasos (Sprint 2)

- [ ] Implementar `AcademicLoadImporter` (Excel → database)
- [ ] Agregar soporte para `bidi streaming (OptimizeSchedules`) para múltiples facultades
- [ ] Implementar política "Cero Huecos" (anti-gap en Rust Fase 4)
- [ ] Agregar métricas y observabilidad (Prometheus)
- [ ] Tests de carga (stress test gRPC)

---

## Notas Arquitectónicas

### Separación de Responsabilidades

- **`ScheduleService`** (CRUD): Mantiene operaciones básicas de `Schedule`
- **`ScheduleOrchestratorService`** (Orquestación): Hidrata datos, llama Rust, persiste resultados
- **`ScheduleOptimizerClient`**: Interfaz con Rust (bajo nivel, manejo de canales gRPC)

### Stateless Design

El motor Rust es 100% stateless. Cada llamada:
1. Hydra completamente los datos (espacios, docentes, disponibilidades)
2. Resuelve en memoria
3. Retorna resultados
4. No persiste nada (Java lo hace)

### Time Representation

- **Java**: `java.time.LocalTime` (00:00-23:59)
- **Protobuf**: `int32` minutos desde medianoche (0-1440)
- **Mapeo**: `ProtoTimeMapper.localTimeToMinutes()` / `minutesToLocalTime()`

---

## Referencias

- [Rust Schedule Engine](../schedule_engine/README.md)
- [gRPC Java Documentation](https://grpc.io/docs/languages/java/)
- [Protocol Buffers v3](https://developers.google.com/protocol-buffers/docs/proto3)

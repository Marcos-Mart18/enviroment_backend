---
name: Phase 2D & 3 Implementation Complete
description: Bidirectional streaming for bulk scheduling + Anti-gap policy + Spanish conflict catalog
type: project
originSessionId: 4c6bfe82-00e7-47f0-a086-ca13055401ad
---
## Phase 2D: Bidirectional Streaming for Bulk Scheduling ✓

### Components Created/Updated

1. **ScheduleOptimizerClient** (updated)
   - Added `asyncStub: ScheduleOptimizerStub` alongside `blockingStub`
   - New method: `optimizeStream(batches, onResponse, onCompleted, onError)`
     - Uses gRPC bidirectional streaming (OptimizeSchedules RPC)
     - Sends multiple FacultyBatchRequest objects
     - Processes FacultyBatchResponse callbacks as they arrive
     - Implements internal CountDownLatch with 300-second timeout
     - Graceful error handling with Consumer callbacks

2. **ScheduleOrchestratorService** (updated)
   - New method: `generateSchedulesForMultipleSchools(List<Long> idProfessionalSchools)`
     - Prepares batch requests for all schools
     - Invokes `grpcClient.optimizeStream()` with response callbacks
     - Persists results atomically per response (non-blocking)
     - Aggregates statistics (scheduled, conflicts, execution time, collision counts)
     - Accumulates error messages for partial failures
     - Returns single aggregated `GenerateScheduleResponse`

3. **GenerateScheduleController** (updated)
   - New endpoint: `POST /api/v1/schedule/generate/bulk`
     - Accepts `GenerateScheduleBulkRequestDTO` with `schoolIds` list
     - Returns aggregated `GenerateScheduleResponseDTO`
     - HTTP 200 if all succeed, 206 (PARTIAL_CONTENT) if partial failure

4. **GenerateScheduleBulkRequestDTO** (new)
   - Path: `dto/orchestrator/`
   - Field: `@NotEmpty List<Long> schoolIds`

### Design Notes

- **Non-blocking Streaming**: Uses async stub for bidirectional communication
- **Atomic Persistence**: Each response persisted immediately (not batched)
- **Timeout Protection**: 300-second stream timeout prevents hanging
- **Error Resilience**: Per-school errors don't halt overall operation
- **Aggregation**: Statistics combined across all schools for summary reporting

### Example Usage

```bash
curl -X POST http://localhost:8088/api/v1/schedule/generate/bulk \
  -H "Content-Type: application/json" \
  -d '{
    "schoolIds": [1, 2, 3, 4, 5]
  }'
```

**Response:**
```json
{
  "success": true,
  "scheduled": 245,
  "conflicts": 12,
  "executionTimeMs": 5432,
  "collisionCount": 87,
  "unresolvedReasons": {
    "NO_CAPACITY_SPACE": 5,
    "TEACHER_COLLISION_MAX_RETRIES": 4,
    "NO_FREE_SLOT": 3
  },
  "message": "Generated schedules for 5 schools. All successful."
}
```

---

## Phase 3: Anti-Gap Policy + Rich Conflict Messages ✓

### Components Created/Updated

1. **schedule.proto** (updated)
   - Added `int32 max_student_gap_minutes = 6` to `FacultyPolicyPayload`
   - Maps to zero-gap or tolerance-based student continuity policies
   - Field doc: "0 = no gap allowed; > 0 = tolerance in minutes"

2. **ConflictReasonCatalog.java** (new)
   - Path: `infrastructure/adapter/grpc/mapper/`
   - Static map: ReasonCode → Spanish message
   - Codes supported:
     - `NO_CAPACITY_SPACE` → "No existe aula con capacidad suficiente..."
     - `DAY_WINDOW_TOO_SMALL` → "La ventana disponible del día es menor..."
     - `SPACE_COLLISION_MAX_RETRIES` → "El aula estuvo ocupada continuamente..."
     - `TEACHER_COLLISION_MAX_RETRIES` → "El docente tiene conflicto de horario..."
     - `NO_FREE_SLOT` → "No se encontró ningún slot disponible..."
     - `PINNED_CONFLICT` → "Una clase fijada colisiona con otra..."
     - `STUDENT_GAP_VIOLATION` → "Incumple la política de continuidad..."
   - Public methods:
     - `getMessage(String reasonCode)` — returns Spanish description
     - `getAllCodes()` — returns set of known codes

3. **ScheduleProtoMapper** (updated)
   - Modified `toFacultyPolicyPayload()`:
     - Maps `FacultyPolicy.minHoursAvailableMargin` (hours) → `maxStudentGapMinutes` (minutes)
     - Formula: `maxGapMinutes = minHoursAvailableMargin * 60`
     - Default: 0 (zero-gap policy) if margin not set

4. **ScheduleOrchestratorService** (updated)
   - Modified `persistScheduleResults()`:
     - Imports `ConflictReasonCatalog`
     - Fetches Spanish description for each conflict's `reasonCode`
     - Logs both English reason and Spanish catalog message
     - Persists Spanish description to database

### Conflict Message Examples

| ReasonCode | Spanish Message |
|---|---|
| NO_CAPACITY_SPACE | "No existe aula con capacidad suficiente para el grupo..." |
| TEACHER_COLLISION_MAX_RETRIES | "El docente tiene conflicto de horario con otro curso..." |
| STUDENT_GAP_VIOLATION | "Incumple la política de continuidad de horarios..." |

### Design Notes

- **Unambiguous Codes**: ReasonCode (e.g., "NO_CAPACITY_SPACE") is machine-readable
- **User-Friendly Descriptions**: Spanish messages explain constraint violations in domain language
- **Extensible Catalog**: New reason codes can be added to ConflictReasonCatalog without code changes
- **Dual Tracking**: Both code and description persisted for auditing and future analytics

### Integration Points

1. **Java ↔ Rust**: `max_student_gap_minutes` sent to engine in proto; engine enforces gap constraint
2. **Conflict Reporting**: Rust returns `reasonCode`; Java maps to Spanish via catalog
3. **Database**: Stores both `conflict_type` (code) and `conflict_description` (Spanish)
4. **REST API**: ResponseDTO includes `unresolvedReasons` map (aggregated reason codes)

---

## Summary

All three phases now complete:

- **Phase 2A**: Sprint 1 gaps fixed (academic space/group injection, JPQL queries)
- **Phase 2B**: Conflict persistence layer (ScheduleConflictEntity + adapter methods)
- **Phase 2C**: Excel import with teacher/course/group resolution
- **Phase 2D**: ✅ Bidirectional streaming for bulk scheduling (non-blocking, aggregated)
- **Phase 3**: ✅ Anti-gap policy field + Spanish conflict reason catalog

### Files Changed Summary

**Streaming (2D):**
- ScheduleOptimizerClient: async stub + optimizeStream()
- ScheduleOrchestratorService: generateSchedulesForMultipleSchools()
- GenerateScheduleController: POST /bulk endpoint
- GenerateScheduleBulkRequestDTO (new)

**Anti-Gap & Catalogs (3):**
- schedule.proto: +max_student_gap_minutes field
- ConflictReasonCatalog (new): Spanish conflict messages
- ScheduleProtoMapper: gap mapping logic
- ScheduleOrchestratorService: catalog integration in persistence

### Database Impact

Schedule conflict records now include:
- `conflict_type` (code): e.g., "NO_CAPACITY_SPACE"
- `conflict_description` (Spanish): e.g., "No existe aula con capacidad suficiente..."

### Next Steps

- Implement Rust side:
  - Add gap constraint solver logic in `src/engine/solver.rs`
  - Test with gap=0 and gap>0 policies
- Add test data with multiple schools
- Performance test bulk streaming with 10+ schools

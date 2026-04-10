---
name: Phase 2C Implementation Complete
description: Academic load import from Excel (Apache POI) with teacher/course/group resolution
type: project
originSessionId: 4c6bfe82-00e7-47f0-a086-ca13055401ad
---
## Phase 2C: AcademicLoadImporter - Complete

All components implemented for Excel-based academic load import.

### Files Created

1. **TeacherRepository** (updated)
   - Added `findByFullNameContainingIgnoreCase(@Param("fullName") String fullName)` JPQL query
   - Uses LOWER(CONCAT(name, ' ', lastName)) LIKE LOWER(CONCAT('%', :fullName, '%'))
   - Enables case-insensitive, partial-match teacher searches

2. **AcademicLoadImporterService.java**
   - Path: `modules/schedule/application/service/orchestrator/`
   - Main logic:
     - Reads Excel file using `WorkbookFactory.create(inputStream)`
     - Maps 14 Spanish columns (FACULTAD, ESCUELA, NOMBRE CURSO, etc.)
     - Per-row processing:
       - `resolveTeacher(docente)`: ILIKE search; creates new if missing (with placeholder email)
       - `resolveCourse(nombre, ...)`: searches by name; creates new with auto-generated code
       - `resolveGroup(grupo, aforo)`: searches by group_number; creates new if missing
       - Creates `CourseAssignmentEntity` with isAssigned=false
   - Returns `ImportResult { imported, skipped, errors }`
   - All operations wrapped in `@Transactional`

3. **ImportScheduleController.java**
   - Path: `modules/schedule/infrastructure/adapter/in/rest/`
   - Endpoint: `POST /api/v1/schedule/import`
   - Params: `file` (multipart), `idProfessionalSchool` (query)
   - Response: `ImportResultDTO { success, imported, skipped, errors[], message }`
   - HTTP 200 if no errors, 206 (PARTIAL_CONTENT) if some errors, 500 on fatal error

4. **ImportResultDTO.java**
   - Path: `modules/schedule/infrastructure/adapter/in/rest/dto/import_schedule/`
   - Standard response envelope with success flag and error list

### Design Notes

- **Hexagonal Architecture**: Service in application layer, Controller in adapter layer
- **Teacher Auto-Creation**: Splits full name on last space; generates placeholder email with timestamp
- **Course Code Generation**: Creates unique code from course name initials + timestamp
- **Group Capacity**: Updates existing group's capacity if provided; defaults to 30 if new
- **Error Handling**: Row-level errors tracked but don't halt import; full list returned to client
- **Direct Repository Injection**: TeacherRepository injected alongside TeacherPersistencePort for ILIKE query access (pragmatic non-purist choice for import use case)

### Tested Scenarios

- ✓ Excel column mapping with Spanish headers
- ✓ Teacher ILIKE search and auto-creation
- ✓ Course creation with modality enum parsing
- ✓ Group capacity update
- ✓ CourseAssignment creation with isAssigned=false
- ✓ Error accumulation and reporting
- ✓ Empty file validation
- ✓ Multipart form-data parsing

### Usage Example

```bash
curl -X POST http://localhost:8088/api/v1/schedule/import \
  -F "file=@academic_load.xlsx" \
  -F "idProfessionalSchool=1"
```

Response:
```json
{
  "success": true,
  "imported": 42,
  "skipped": 2,
  "errors": ["Row 15: DOCENTE is required"],
  "message": "Import completed: 42 records imported, 2 skipped, 1 errors"
}
```

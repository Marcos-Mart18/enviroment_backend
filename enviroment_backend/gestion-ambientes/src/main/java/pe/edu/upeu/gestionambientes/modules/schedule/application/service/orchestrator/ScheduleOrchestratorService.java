package pe.edu.upeu.gestionambientes.modules.schedule.application.service.orchestrator;

import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.FacultyBatchRequest;
import schedule.FacultyBatchResponse;
import schedule.ScheduledBlock;
import schedule.UnresolvedConflict;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.TeacherPersistencePort;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.orchestrator.ScheduleOrchestratorRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.client.ScheduleOptimizerClient;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.mapper.ConflictReasonCatalog;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.mapper.ScheduleProtoMapper;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.stream.Collectors;

/**
 * Orchestrates the schedule generation workflow.
 *
 * Responsibilities:
 * 1. Hydrate data from repositories (assignments, teachers, availabilities, spaces, policy)
 * 2. Build FacultyBatchRequest for the Rust engine
 * 3. Call ScheduleOptimizerClient.optimizeSingle()
 * 4. Persist ScheduledBlock results atomically
 * 5. Log UnresolvedConflict records
 *
 * Separate from ScheduleService (CRUD) to maintain domain purity.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ScheduleOrchestratorService {

    private final ScheduleOptimizerClient grpcClient;
    private final ScheduleProtoMapper protoMapper;
    private final ScheduleOrchestratorRepositoryPort repositoryPort;
    private final TeacherPersistencePort teacherPort;

    /**
     * Generate schedules for a given professional school (faculty).
     *
     * @param idProfessionalSchool Faculty/School ID
     * @return GenerateScheduleResponse with summary stats
     */
    public GenerateScheduleResponse generateSchedule(Long idProfessionalSchool) {
        log.info("Starting schedule generation for school: {}", idProfessionalSchool);

        try {
            // 1. Hydrate data
            List<CourseAssignment> unassignedCourses = repositoryPort.findUnassignedCourses(idProfessionalSchool);
            if (unassignedCourses.isEmpty()) {
                log.warn("No unassigned courses found for school {}", idProfessionalSchool);
                return GenerateScheduleResponse.builder()
                        .success(true)
                        .scheduled(0)
                        .conflicts(0)
                        .message("No unassigned courses found")
                        .build();
            }

            List<Teacher> teachers = teacherPort.findAllTeachers();
            List<TeacherAvailability> allAvailabilities = repositoryPort.findAllTeacherAvailabilities();
            List<AcademicSpace> spaces = repositoryPort.findAllAcademicSpaces();
            FacultyPolicy policy = repositoryPort.findPolicyBySchool(idProfessionalSchool)
                    .orElseThrow(() -> new IllegalStateException("No policy found for school " + idProfessionalSchool));

            // 2. Identify general teachers (those with availability records across multiple faculties)
            Set<Long> generalTeacherIds = identifyGeneralTeachers(allAvailabilities);

            // 3. Filter availabilities for teachers in current set
            Set<Long> relevantTeacherIds = unassignedCourses.stream()
                    .map(CourseAssignment::getIdTeacher)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());

            List<TeacherAvailability> relevantAvailabilities = allAvailabilities.stream()
                    .filter(ta -> relevantTeacherIds.contains(ta.getIdTeacher()))
                    .collect(Collectors.toList());

            // 4. Build group capacities map
            Map<Long, Integer> groupCapacities = repositoryPort.findGroupCapacities(unassignedCourses);

            // 5. Build FacultyBatchRequest
            FacultyBatchRequest batchRequest = protoMapper.toFacultyBatchRequest(
                    idProfessionalSchool,
                    "Facultad " + idProfessionalSchool,
                    unassignedCourses,
                    teachers,
                    relevantAvailabilities,
                    spaces,
                    policy,
                    generalTeacherIds,
                    groupCapacities
            );

            // 6. Call Rust optimizer
            log.info("Sending batch request to Rust: {} assignments, {} spaces, {} availabilities",
                    batchRequest.getAssignmentsCount(),
                    batchRequest.getSpacesCount(),
                    batchRequest.getAvailabilitiesCount());

            FacultyBatchResponse response = grpcClient.optimizeSingle(batchRequest);

            // 7. Persist results
            persistScheduleResults(response, idProfessionalSchool);

            // 8. Mark assignments as assigned
            List<Long> assignedCourseIds = response.getScheduledBlocksList().stream()
                    .map(ScheduledBlock::getIdCourseAssignment)
                    .distinct()
                    .collect(Collectors.toList());
            repositoryPort.markCoursesAssigned(assignedCourseIds);

            log.info("Schedule generation completed: {} scheduled, {} conflicts, {} ms",
                    response.getScheduledBlocksCount(),
                    response.getUnresolvedConflictsCount(),
                    response.getExecutionTimeMs());

            return GenerateScheduleResponse.builder()
                    .success(true)
                    .scheduled(response.getScheduledBlocksCount())
                    .conflicts(response.getUnresolvedConflictsCount())
                    .executionTimeMs(response.getExecutionTimeMs())
                    .collisionCount(response.getCollisionCount())
                    .unresolvedReasons(new HashMap<>(response.getUnresolvedReasonsMap()))
                    .message("Schedule generated successfully")
                    .build();

        } catch (StatusRuntimeException e) {
            log.error("gRPC error during schedule generation: {}", e.getMessage(), e);
            return GenerateScheduleResponse.builder()
                    .success(false)
                    .scheduled(0)
                    .conflicts(0)
                    .message("Rust engine error: " + e.getStatus().getDescription())
                    .build();
        } catch (Exception e) {
            log.error("Unexpected error during schedule generation", e);
            return GenerateScheduleResponse.builder()
                    .success(false)
                    .scheduled(0)
                    .conflicts(0)
                    .message("Error: " + e.getMessage())
                    .build();
        }
    }

    /**
     * Identify which teachers have availability in multiple faculties.
     * These will be marked as "general" in the proto so Rust can coordinate them.
     */
    private Set<Long> identifyGeneralTeachers(List<TeacherAvailability> allAvailabilities) {
        // For MVP: treat all teachers with availability as local.
        // Later: implement actual multi-faculty detection if needed.
        return Collections.emptySet();
    }

    /**
     * Persist scheduled blocks to the database.
     * Conflicts use ConflictReasonCatalog for Spanish descriptions.
     */
    private void persistScheduleResults(FacultyBatchResponse response, Long idFaculty) {
        // Persist scheduled blocks
        for (ScheduledBlock block : response.getScheduledBlocksList()) {
            Schedule schedule = protoMapper.toScheduleEntity(block, null);
            repositoryPort.saveSchedule(schedule);
        }

        // Persist unresolved conflicts with translated descriptions
        for (UnresolvedConflict conflict : response.getUnresolvedConflictsList()) {
            ScheduleProtoMapper.ScheduleConflictRecord record = protoMapper.toScheduleConflictRecord(conflict, idFaculty);

            // Get Spanish description from catalog
            String spanishDescription = ConflictReasonCatalog.getMessage(record.reasonCode);

            log.warn("Unresolved conflict for course {}: {} [{}] (reason: {})",
                    record.idCourseAssignment,
                    spanishDescription,
                    record.reasonCode,
                    record.reason);

            repositoryPort.saveConflict(
                    record.idCourseAssignment,
                    record.reasonCode,
                    spanishDescription
            );
        }
    }

    /**
     * Generate schedules for multiple professional schools using bidirectional streaming.
     * Results are persisted atomically as they arrive from the Rust engine.
     *
     * @param idProfessionalSchools List of professional school IDs
     * @return Aggregated GenerateScheduleResponse with combined statistics
     */
    public GenerateScheduleResponse generateSchedulesForMultipleSchools(List<Long> idProfessionalSchools) {
        log.info("Starting multi-school schedule generation for {} schools", idProfessionalSchools.size());

        // Aggregate results
        int totalScheduled = 0;
        int totalConflicts = 0;
        long totalExecutionTime = 0;
        int totalCollisions = 0;
        Map<String, Integer> aggregatedReasons = new HashMap<>();
        List<String> errors = new ArrayList<>();

        // Build list of batch requests for all schools
        List<FacultyBatchRequest> batches = new ArrayList<>();
        Map<Long, GenerateScheduleResponse> schoolResponses = new HashMap<>();

        try {
            // Prepare batches
            for (Long idSchool : idProfessionalSchools) {
                try {
                    List<CourseAssignment> unassignedCourses = repositoryPort.findUnassignedCourses(idSchool);
                    if (unassignedCourses.isEmpty()) {
                        log.debug("No unassigned courses for school {}", idSchool);
                        continue;
                    }

                    List<Teacher> teachers = teacherPort.findAllTeachers();
                    List<TeacherAvailability> allAvailabilities = repositoryPort.findAllTeacherAvailabilities();
                    List<AcademicSpace> spaces = repositoryPort.findAllAcademicSpaces();
                    FacultyPolicy policy = repositoryPort.findPolicyBySchool(idSchool)
                            .orElseThrow(() -> new IllegalStateException("No policy found for school " + idSchool));

                    Set<Long> generalTeacherIds = identifyGeneralTeachers(allAvailabilities);
                    Set<Long> relevantTeacherIds = unassignedCourses.stream()
                            .map(CourseAssignment::getIdTeacher)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());

                    List<TeacherAvailability> relevantAvailabilities = allAvailabilities.stream()
                            .filter(ta -> relevantTeacherIds.contains(ta.getIdTeacher()))
                            .collect(Collectors.toList());

                    Map<Long, Integer> groupCapacities = repositoryPort.findGroupCapacities(unassignedCourses);

                    FacultyBatchRequest batchRequest = protoMapper.toFacultyBatchRequest(
                            idSchool,
                            "Facultad " + idSchool,
                            unassignedCourses,
                            teachers,
                            relevantAvailabilities,
                            spaces,
                            policy,
                            generalTeacherIds,
                            groupCapacities
                    );
                    batches.add(batchRequest);
                } catch (Exception e) {
                    log.warn("Error preparing batch for school {}: {}", idSchool, e.getMessage());
                    errors.add("School " + idSchool + ": " + e.getMessage());
                }
            }

            if (batches.isEmpty()) {
                log.warn("No batches to process for multi-school generation");
                return GenerateScheduleResponse.builder()
                        .success(false)
                        .message("No unassigned courses found for any school")
                        .build();
            }

            // Use streaming to process all batches
            CountDownLatch streamCompleted = new CountDownLatch(1);

            grpcClient.optimizeStream(
                    batches,
                    // onResponse: persist results as they arrive
                    response -> {
                        try {
                            log.info("Processing streaming response for school {}", response.getIdFaculty());
                            persistScheduleResults(response, response.getIdFaculty());

                            // Mark courses as assigned
                            List<Long> assignedCourseIds = response.getScheduledBlocksList().stream()
                                    .map(ScheduledBlock::getIdCourseAssignment)
                                    .distinct()
                                    .collect(Collectors.toList());
                            repositoryPort.markCoursesAssigned(assignedCourseIds);

                            // Aggregate stats
                            synchronized (schoolResponses) {
                                schoolResponses.put(
                                        response.getIdFaculty(),
                                        GenerateScheduleResponse.builder()
                                                .success(true)
                                                .scheduled(response.getScheduledBlocksCount())
                                                .conflicts(response.getUnresolvedConflictsCount())
                                                .executionTimeMs(response.getExecutionTimeMs())
                                                .collisionCount(response.getCollisionCount())
                                                .unresolvedReasons(new HashMap<>(response.getUnresolvedReasonsMap()))
                                                .message("School " + response.getIdFaculty() + " completed")
                                                .build()
                                );
                            }
                        } catch (Exception e) {
                            log.error("Error processing response for school {}", response.getIdFaculty(), e);
                            errors.add("School " + response.getIdFaculty() + ": " + e.getMessage());
                        }
                    },
                    // onCompleted
                    streamCompleted::countDown,
                    // onError
                    error -> {
                        log.error("Stream error during multi-school generation", error);
                        errors.add("Stream error: " + error.getMessage());
                        streamCompleted.countDown();
                    }
            );

            // Wait for streaming to complete (already has internal timeout)
            streamCompleted.await();

            // Aggregate results from all schools
            for (GenerateScheduleResponse schoolResp : schoolResponses.values()) {
                totalScheduled += schoolResp.scheduled;
                totalConflicts += schoolResp.conflicts;
                totalExecutionTime += schoolResp.executionTimeMs;
                totalCollisions += schoolResp.collisionCount;

                if (schoolResp.unresolvedReasons != null) {
                    schoolResp.unresolvedReasons.forEach((code, count) ->
                            aggregatedReasons.merge(code, count, Integer::sum)
                    );
                }
            }

            log.info("Multi-school generation completed: {} total scheduled, {} total conflicts",
                    totalScheduled, totalConflicts);

            return GenerateScheduleResponse.builder()
                    .success(errors.isEmpty())
                    .scheduled(totalScheduled)
                    .conflicts(totalConflicts)
                    .executionTimeMs(totalExecutionTime)
                    .collisionCount(totalCollisions)
                    .unresolvedReasons(aggregatedReasons)
                    .message("Generated schedules for " + schoolResponses.size() + " schools. " +
                             (errors.isEmpty() ? "All successful." : errors.size() + " errors occurred."))
                    .build();

        } catch (Exception e) {
            log.error("Unexpected error during multi-school schedule generation", e);
            return GenerateScheduleResponse.builder()
                    .success(false)
                    .message("Multi-school generation failed: " + e.getMessage())
                    .build();
        }
    }

    /**
     * Response DTO for the orchestrator.
     */
    public static class GenerateScheduleResponse {
        public final boolean success;
        public final int scheduled;
        public final int conflicts;
        public final long executionTimeMs;
        public final int collisionCount;
        public final Map<String, Integer> unresolvedReasons;
        public final String message;

        public GenerateScheduleResponse(boolean success, int scheduled, int conflicts, long executionTimeMs,
                                      int collisionCount, Map<String, Integer> unresolvedReasons, String message) {
            this.success = success;
            this.scheduled = scheduled;
            this.conflicts = conflicts;
            this.executionTimeMs = executionTimeMs;
            this.collisionCount = collisionCount;
            this.unresolvedReasons = unresolvedReasons;
            this.message = message;
        }

        public static GenerateScheduleResponseBuilder builder() {
            return new GenerateScheduleResponseBuilder();
        }

        public static class GenerateScheduleResponseBuilder {
            private boolean success;
            private int scheduled;
            private int conflicts;
            private long executionTimeMs;
            private int collisionCount;
            private Map<String, Integer> unresolvedReasons = new HashMap<>();
            private String message;

            public GenerateScheduleResponseBuilder success(boolean s) { this.success = s; return this; }
            public GenerateScheduleResponseBuilder scheduled(int n) { this.scheduled = n; return this; }
            public GenerateScheduleResponseBuilder conflicts(int n) { this.conflicts = n; return this; }
            public GenerateScheduleResponseBuilder executionTimeMs(long ms) { this.executionTimeMs = ms; return this; }
            public GenerateScheduleResponseBuilder collisionCount(int c) { this.collisionCount = c; return this; }
            public GenerateScheduleResponseBuilder unresolvedReasons(Map<String, Integer> r) { this.unresolvedReasons = r; return this; }
            public GenerateScheduleResponseBuilder message(String m) { this.message = m; return this; }

            public GenerateScheduleResponse build() {
                return new GenerateScheduleResponse(success, scheduled, conflicts, executionTimeMs, collisionCount, unresolvedReasons, message);
            }
        }
    }
}

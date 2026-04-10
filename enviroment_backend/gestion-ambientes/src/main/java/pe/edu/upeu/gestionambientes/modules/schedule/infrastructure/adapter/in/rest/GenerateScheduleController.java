package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import pe.edu.upeu.gestionambientes.modules.schedule.application.service.orchestrator.ScheduleOrchestratorService;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator.GenerateScheduleRequestDTO;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator.GenerateScheduleResponseDTO;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator.GenerateScheduleBulkRequestDTO;

import java.util.List;

/**
 * REST Controller for schedule orchestration endpoints.
 *
 * Exposes:
 * - POST /api/v1/schedule/generate - Trigger schedule generation for a faculty
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/schedule")
@RequiredArgsConstructor
public class GenerateScheduleController {

    private final ScheduleOrchestratorService orchestrator;

    /**
     * Generate schedules for a given professional school.
     *
     * @param request GenerateScheduleRequestDTO containing idProfessionalSchool
     * @return GenerateScheduleResponseDTO with results
     */
    @PostMapping("/generate")
    public ResponseEntity<GenerateScheduleResponseDTO> generateSchedule(
            @Valid @RequestBody GenerateScheduleRequestDTO request) {
        log.info("Received schedule generation request for school: {}", request.getIdProfessionalSchool());

        try {
            ScheduleOrchestratorService.GenerateScheduleResponse result =
                    orchestrator.generateSchedule(request.getIdProfessionalSchool());

            GenerateScheduleResponseDTO response = GenerateScheduleResponseDTO.builder()
                    .success(result.success)
                    .scheduled(result.scheduled)
                    .conflicts(result.conflicts)
                    .executionTimeMs(result.executionTimeMs)
                    .collisionCount(result.collisionCount)
                    .unresolvedReasons(result.unresolvedReasons)
                    .message(result.message)
                    .build();

            HttpStatus status = result.success ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            return ResponseEntity.status(status).body(response);

        } catch (Exception e) {
            log.error("Error generating schedule", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(GenerateScheduleResponseDTO.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Generate schedules for multiple professional schools using bidirectional streaming.
     * Results are persisted as they arrive from the Rust engine.
     *
     * @param request GenerateBulkScheduleRequestDTO containing list of school IDs
     * @return GenerateScheduleResponseDTO with aggregated results
     */
    @PostMapping("/generate/bulk")
    public ResponseEntity<GenerateScheduleResponseDTO> generateSchedulesBulk(
            @Valid @RequestBody GenerateScheduleBulkRequestDTO request) {
        log.info("Received bulk schedule generation request for {} schools", request.getSchoolIds().size());

        try {
            ScheduleOrchestratorService.GenerateScheduleResponse result =
                    orchestrator.generateSchedulesForMultipleSchools(request.getSchoolIds());

            GenerateScheduleResponseDTO response = GenerateScheduleResponseDTO.builder()
                    .success(result.success)
                    .scheduled(result.scheduled)
                    .conflicts(result.conflicts)
                    .executionTimeMs(result.executionTimeMs)
                    .collisionCount(result.collisionCount)
                    .unresolvedReasons(result.unresolvedReasons)
                    .message(result.message)
                    .build();

            HttpStatus status = result.success ? HttpStatus.OK : HttpStatus.PARTIAL_CONTENT;
            return ResponseEntity.status(status).body(response);

        } catch (Exception e) {
            log.error("Error generating bulk schedules", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(GenerateScheduleResponseDTO.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Health check for the schedule service.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Schedule service is healthy");
    }
}

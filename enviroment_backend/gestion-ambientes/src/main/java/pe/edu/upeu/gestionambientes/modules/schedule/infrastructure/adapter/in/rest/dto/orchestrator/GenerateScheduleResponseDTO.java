package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Response DTO for schedule generation endpoint.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateScheduleResponseDTO {

    private boolean success;
    private int scheduled;
    private int conflicts;
    private long executionTimeMs;
    private int collisionCount;
    private Map<String, Integer> unresolvedReasons;
    private String message;
}

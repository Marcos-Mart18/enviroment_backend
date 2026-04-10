package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * Request DTO for bulk schedule generation endpoint.
 * Triggers bidirectional streaming to the Rust engine for multiple schools.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateScheduleBulkRequestDTO {

    @NotEmpty(message = "schoolIds list cannot be empty")
    private List<Long> schoolIds;
}

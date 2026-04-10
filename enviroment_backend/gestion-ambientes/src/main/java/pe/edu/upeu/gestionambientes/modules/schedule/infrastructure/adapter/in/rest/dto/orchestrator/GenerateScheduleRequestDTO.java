package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for schedule generation endpoint.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateScheduleRequestDTO {

    @NotNull(message = "idProfessionalSchool is required")
    private Long idProfessionalSchool;

    private String facultyName;
}

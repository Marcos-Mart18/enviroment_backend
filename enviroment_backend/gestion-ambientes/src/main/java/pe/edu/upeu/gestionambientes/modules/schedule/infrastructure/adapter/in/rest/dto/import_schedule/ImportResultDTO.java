package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.import_schedule;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response DTO for academic load import endpoint.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImportResultDTO {
    private boolean success;
    private int imported;
    private int skipped;
    private List<String> errors;
    private String message;
}

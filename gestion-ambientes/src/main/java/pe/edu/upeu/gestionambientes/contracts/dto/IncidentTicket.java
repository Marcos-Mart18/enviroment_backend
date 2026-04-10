package pe.edu.upeu.gestionambientes.contracts.dto;

import java.time.OffsetDateTime;

public record IncidentTicket(
        Long id,
        String externalCode,
        String summary,
        String severity,
        String status,
        OffsetDateTime reportedAt
) {
}

package pe.edu.upeu.gestionambientes.contracts.dto;

import java.math.BigDecimal;

public record EnvironmentStatus(
        Long id,
        String classroomCode,
        BigDecimal occupancyPercentage,
        BigDecimal temperatureCelsius
) {
}

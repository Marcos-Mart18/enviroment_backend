package pe.edu.upeu.gestionambientes.contracts.dto;

import java.time.LocalDateTime;

public record ScheduleSlot(
        Long id,
        LocalDateTime startAt,
        LocalDateTime endAt,
        String classroomCode,
        String courseCode
) {
}

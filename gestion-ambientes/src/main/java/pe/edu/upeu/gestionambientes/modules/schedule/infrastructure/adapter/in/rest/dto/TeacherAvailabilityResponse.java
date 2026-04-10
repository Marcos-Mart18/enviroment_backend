package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherAvailabilityResponse {
    
    private Long idAvailability;
    private Long idTeacher;
    private Long idWeekDay;
    private LocalTime startTime;
    private LocalTime endTime;
    private Boolean isAvailable;
}
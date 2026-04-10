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
public class FacultyPolicyResponse {
    
    private Long idFacultyPolicy;
    private Integer idProfessionalSchool;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer travelMarginMinutes;
    private Integer maxHoursPerDay;
    private Integer maxConsecutiveHours;
    private Boolean allowSplit;
    private Integer minHoursAvailableMargin;
    private Boolean isActive;
}
package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyPolicyRequest {
    
    private Integer idProfessionalSchool;
    
    @NotNull(message = "Start time is required")
    private LocalTime startTime;
    
    @NotNull(message = "End time is required")
    private LocalTime endTime;
    
    private Integer travelMarginMinutes;
    
    private Integer maxHoursPerDay;
    
    private Integer maxConsecutiveHours;
    
    private Boolean allowSplit;
    
    private Integer minHoursAvailableMargin;
    
    private Boolean isActive;
}
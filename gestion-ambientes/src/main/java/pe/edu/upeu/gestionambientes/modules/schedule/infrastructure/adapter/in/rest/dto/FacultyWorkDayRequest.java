package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyWorkDayRequest {
    
    private Long idFacultyPolicy;
    
    private Integer idProfessionalSchool;
    
    @NotNull(message = "Week day ID is required")
    private Long idWeekDay;
    
    @NotNull(message = "isWorkDay is required")
    private Boolean isWorkDay;
}
package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyWorkDayResponse {
    
    private Long idWorkDay;
    private Long idFacultyPolicy;
    private Integer idProfessionalSchool;
    private Long idWeekDay;
    private Boolean isWorkDay;
}
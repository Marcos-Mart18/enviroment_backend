package pe.edu.upeu.gestionambientes.modules.schedule.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyWorkDay {
    private Long idWorkDay;
    private Long idFacultyPolicy;
    private Integer idProfessionalSchool;
    private Long idWeekDay;
    private Boolean isWorkDay;
}
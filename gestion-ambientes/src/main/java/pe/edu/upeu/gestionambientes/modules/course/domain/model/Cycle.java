package pe.edu.upeu.gestionambientes.modules.course.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cycle {
    private Long idCycle;
    private String name;
    private Long idProfessionalSchool;
    private ProfessionalSchool professionalSchool;

    public Cycle(Long idCycle, String name, Long idProfessionalSchool) {
        this.idCycle = idCycle;
        this.name = name;
        this.idProfessionalSchool = idProfessionalSchool;
    }
}
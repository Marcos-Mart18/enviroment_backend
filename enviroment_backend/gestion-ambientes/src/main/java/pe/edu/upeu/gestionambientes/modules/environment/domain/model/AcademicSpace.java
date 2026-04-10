package pe.edu.upeu.gestionambientes.modules.environment.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicSpace {
    private Long idAcademicSpace;
    private String spaceName;
    private String observation;
    private int capacity;
    private State state;
    private Floor floor;
    private TypeAcademicSpace typeAcademicSpace;
}
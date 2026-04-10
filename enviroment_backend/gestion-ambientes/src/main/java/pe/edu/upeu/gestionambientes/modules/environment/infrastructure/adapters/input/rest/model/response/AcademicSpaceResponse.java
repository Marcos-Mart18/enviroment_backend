package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicSpaceResponse {
    private Long idAcademicSpace;
    private String spaceName;
    private String observation;
    private int capacity;
    private Long idFloor;
    private Long idState;
    private Long idTypeAcademicSpace;
}
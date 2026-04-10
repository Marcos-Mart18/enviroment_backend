package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response;

import lombok.*;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TypeAcademicSpaceResponse {
    private Long idTypeAcademicSpace;
    private String name;
    private Boolean isActive;
}

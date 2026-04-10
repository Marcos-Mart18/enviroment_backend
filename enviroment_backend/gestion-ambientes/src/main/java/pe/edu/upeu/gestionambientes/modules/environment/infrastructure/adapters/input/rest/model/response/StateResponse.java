package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response;

import lombok.*;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StateResponse {
    private long idState;
    private String name;
    private Boolean isActive;
}

package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response;

import lombok.*;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BuildingResponse {
    private Long idBuilding;
    private String name;
    private Boolean isActive;
}

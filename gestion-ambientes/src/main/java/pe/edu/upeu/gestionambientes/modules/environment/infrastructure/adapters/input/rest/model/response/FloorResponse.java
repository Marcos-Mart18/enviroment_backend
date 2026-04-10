package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FloorResponse {
    private Long idFloor;
    private int FlatNumber;
    private Boolean isActive;
    private BuildingResponse building;
}

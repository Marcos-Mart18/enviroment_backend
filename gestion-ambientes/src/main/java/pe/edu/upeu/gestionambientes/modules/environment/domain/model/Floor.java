package pe.edu.upeu.gestionambientes.modules.environment.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Floor {
    private Long idFloor;
    private int flatNumber;
    private Boolean isActive;
    private Building building;
}
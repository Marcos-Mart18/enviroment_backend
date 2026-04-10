package pe.edu.upeu.gestionambientes.modules.environment.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Building {
    private Long idBuilding;
    private String name;
    private Boolean isActive;
}
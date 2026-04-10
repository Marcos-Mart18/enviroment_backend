package pe.edu.upeu.gestionambientes.modules.environment.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class State {
    private Long idState;
    private String name;
    private Boolean isActive;
}
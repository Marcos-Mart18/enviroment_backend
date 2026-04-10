package pe.edu.upeu.gestionambientes.modules.environment.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TypeAcademicSpace {
    private Long idTypeAcademicSpace;
    private String name;
    private Boolean isActive;
}
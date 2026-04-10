package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.input.rest.model.response;

import lombok.Data;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.CategoryResource;

@Data
public class ResourceTypeResponse {
    private Long idResourceType;
    private String name;
    private Boolean isActive;
    private CategoryResource categoryResource;
}

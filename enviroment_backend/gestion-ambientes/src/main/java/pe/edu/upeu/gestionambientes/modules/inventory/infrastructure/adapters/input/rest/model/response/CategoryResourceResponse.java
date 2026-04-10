package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.input.rest.model.response;

import lombok.Data;

@Data
public class CategoryResourceResponse {
    private Long idCategoryResource;
    private String name;
    private Boolean isActive;
}

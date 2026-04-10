package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.input.rest.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryResourceRequest {
    @NotBlank
    private String name;
    @NotNull
    private Boolean isActive;
}

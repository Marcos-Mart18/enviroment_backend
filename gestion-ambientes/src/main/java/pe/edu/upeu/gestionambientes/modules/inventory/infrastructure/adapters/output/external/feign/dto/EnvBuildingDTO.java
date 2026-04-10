package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EnvBuildingDTO {
    @JsonProperty("id_building")
    private Long idBuilding;
    @JsonProperty("name")
    private String name;
    @JsonProperty("is_active")
    private Boolean isActive;
}
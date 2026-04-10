package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class GroupCreateRequest {

    @NotBlank(message = "El campo numeroGrupo no puede estar vacio ni ser nulo")
    private String groupNumber;

    @NotNull(message = "El campo capacidad no puede ser nulo")
    @Positive(message = "El campo capacidad debe ser mayor que cero")
    private Integer capacity;

    // idCycle removed - no cycle table in new schema

    @JsonProperty("numeroGrupo")
    public String getGroupNumber() { return groupNumber; }

    @JsonProperty("numeroGrupo")
    public void setGroupNumber(String groupNumber) { this.groupNumber = groupNumber; }

    @JsonProperty("capacidad")
    public Integer getCapacity() { return capacity; }

    @JsonProperty("capacidad")
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}

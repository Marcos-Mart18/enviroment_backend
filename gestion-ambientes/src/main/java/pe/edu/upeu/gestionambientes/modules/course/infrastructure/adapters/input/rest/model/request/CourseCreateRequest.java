package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseCreateRequest {

    @NotBlank(message = "El campo codigo no puede estar vacio ni ser nulo")
    private String code;

    @NotBlank(message = "El campo nombre no puede estar vacio ni ser nulo")
    private String name;

    @NotNull(message = "El campo horasTotales no puede ser nulo")
    @Positive(message = "El campo horasTotales debe ser mayor que cero")
    private Integer totalHours;

    @JsonProperty("codigo")
    public String getCode() {
        return code;
    }

    @JsonProperty("codigo")
    public void setCode(String code) {
        this.code = code;
    }

    @JsonProperty("nombre")
    public String getName() {
        return name;
    }

    @JsonProperty("nombre")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("horasTotales")
    public Integer getTotalHours() {
        return totalHours;
    }

    @JsonProperty("horasTotales")
    public void setTotalHours(Integer totalHours) {
        this.totalHours = totalHours;
    }
}

package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class TeacherCreateRequest {

    @NotBlank(message = "El campo nombre no puede estar vacio ni ser nulo")
    private String name;

    @NotBlank(message = "El campo apellido no puede estar vacio ni ser nulo")
    private String lastName;

    @NotBlank(message = "El campo correo no puede estar vacio ni ser nulo")
    @Email(message = "El campo correo debe tener un formato valido")
    private String email;

    @JsonProperty("nombre")
    public String getName() {
        return name;
    }

    @JsonProperty("nombre")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("apellido")
    public String getLastName() {
        return lastName;
    }

    @JsonProperty("apellido")
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @JsonProperty("correo")
    public String getEmail() {
        return email;
    }

    @JsonProperty("correo")
    public void setEmail(String email) {
        this.email = email;
    }
}

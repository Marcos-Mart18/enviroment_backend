package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TeacherResponse {

    private Long idTeacher;
    private String name;
    private String lastName;
    private String email;
    private Boolean isActive;

    @JsonProperty("idDocente")
    public Long getIdTeacher() {
        return idTeacher;
    }

    @JsonProperty("idDocente")
    public void setIdTeacher(Long idTeacher) {
        this.idTeacher = idTeacher;
    }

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

    @JsonProperty("nombreCompleto")
    public String getFullName() {
        return name + " " + lastName;
    }

    @JsonProperty("nombreCompleto")
    public void setFullName(String fullName) {
        this.name = fullName;
    }

    @JsonProperty("correo")
    public String getEmail() {
        return email;
    }

    @JsonProperty("correo")
    public void setEmail(String email) {
        this.email = email;
    }

    @JsonProperty("estaActivo")
    public Boolean getIsActive() {
        return isActive;
    }

    @JsonProperty("estaActivo")
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}

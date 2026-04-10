package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public class CourseAssignmentCreateRequest {

    @NotNull(message = "El campo idDocente no puede ser nulo")
    private Long idTeacher;

    @NotNull(message = "El campo idGrupo no puede ser nulo")
    private Long idGroup;

    @JsonProperty("idDocente")
    public Long getIdTeacher() {
        return idTeacher;
    }

    @JsonProperty("idDocente")
    public void setIdTeacher(Long idTeacher) {
        this.idTeacher = idTeacher;
    }

    @JsonProperty("idGrupo")
    public Long getIdGroup() {
        return idGroup;
    }

    @JsonProperty("idGrupo")
    public void setIdGroup(Long idGroup) {
        this.idGroup = idGroup;
    }
}

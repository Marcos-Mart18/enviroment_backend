package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CourseAssignmentResponse {

    private Long idAssignment;
    private Long idTeacher;

    @JsonProperty("idAsignacion")
    public Long getIdAssignment() { return idAssignment; }

    @JsonProperty("idAsignacion")
    public void setIdAssignment(Long idAssignment) { this.idAssignment = idAssignment; }

    @JsonProperty("idDocente")
    public Long getIdTeacher() { return idTeacher; }

    @JsonProperty("idDocente")
    public void setIdTeacher(Long idTeacher) { this.idTeacher = idTeacher; }
}
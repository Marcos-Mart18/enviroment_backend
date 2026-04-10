package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CourseResponse {

    private Long idCourse;
    private String code;
    private String name;
    private Integer totalHours;

    @JsonProperty("idCurso")
    public Long getIdCourse() {
        return idCourse;
    }

    @JsonProperty("idCurso")
    public void setIdCourse(Long idCourse) {
        this.idCourse = idCourse;
    }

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

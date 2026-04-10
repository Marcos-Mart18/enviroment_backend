package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class CourseType {
    private Long idCourseType;
    private String name;

    public CourseType() {
    }

    public CourseType(Long idCourseType, String name) {
        this.idCourseType = idCourseType;
        this.name = name;
    }

    public Long getIdCourseType() { return idCourseType; }
    public void setIdCourseType(Long idCourseType) { this.idCourseType = idCourseType; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
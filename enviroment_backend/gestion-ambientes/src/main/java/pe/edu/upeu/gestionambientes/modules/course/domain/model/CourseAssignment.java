package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class CourseAssignment {

    private Long idAssignment;
    private Long idTeacher;
    private Teacher teacher;

    public CourseAssignment() {
    }

    public CourseAssignment(Long idAssignment, Long idTeacher) {
        this.idAssignment = idAssignment;
        this.idTeacher = idTeacher;
    }

    public Long getIdAssignment() { return idAssignment; }
    public void setIdAssignment(Long idAssignment) { this.idAssignment = idAssignment; }
    public Long getIdTeacher() { return idTeacher; }
    public void setIdTeacher(Long idTeacher) { this.idTeacher = idTeacher; }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
}
package pe.edu.upeu.gestionambientes.modules.course.domain.exception;

public class CourseAssignmentNotFoundException extends RuntimeException {

    public CourseAssignmentNotFoundException() {
        super("Asignación de curso no encontrada");
    }

    public CourseAssignmentNotFoundException(Long id) {
        super("Asignación de curso no encontrada con id: " + id);
    }
}

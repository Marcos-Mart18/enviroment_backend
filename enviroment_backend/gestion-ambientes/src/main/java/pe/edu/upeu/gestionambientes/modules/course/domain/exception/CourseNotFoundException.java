package pe.edu.upeu.gestionambientes.modules.course.domain.exception;

public class CourseNotFoundException extends RuntimeException {

    public CourseNotFoundException() {
        super("Curso no encontrado");
    }

    public CourseNotFoundException(Long id) {
        super("Curso no encontrado con id: " + id);
    }
}

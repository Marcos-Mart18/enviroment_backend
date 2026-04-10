package pe.edu.upeu.gestionambientes.modules.course.domain.exception;

public class TeacherNotFoundException extends RuntimeException {

    public TeacherNotFoundException() {
        super("Docente no encontrado");
    }

    public TeacherNotFoundException(Long id) {
        super("Docente no encontrado con id: " + id);
    }
}

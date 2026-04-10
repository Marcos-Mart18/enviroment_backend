package pe.edu.upeu.gestionambientes.modules.course.domain.exception;

public class GroupNotFoundException extends RuntimeException {

    public GroupNotFoundException() {
        super("Grupo no encontrado");
    }

    public GroupNotFoundException(Long id) {
        super("Grupo no encontrado con id: " + id);
    }
}

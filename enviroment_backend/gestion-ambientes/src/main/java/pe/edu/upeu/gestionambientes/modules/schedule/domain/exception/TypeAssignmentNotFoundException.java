package pe.edu.upeu.gestionambientes.modules.schedule.domain.exception;

public class TypeAssignmentNotFoundException extends RuntimeException {
    public TypeAssignmentNotFoundException(Long id) {
        super("TypeAssignment not found with id: " + id);
    }

    public TypeAssignmentNotFoundException() {
        super("TypeAssignment not found");
    }
}

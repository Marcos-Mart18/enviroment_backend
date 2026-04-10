package pe.edu.upeu.gestionambientes.modules.inventory.domain.exception;

public class ResourceAssignmentNotFoundException extends RuntimeException {
    public ResourceAssignmentNotFoundException(Long id) {
        super("ResourceAssignment not found with id: " + id);
    }

    public ResourceAssignmentNotFoundException() {
        super("ResourceAssignment not found");
    }
}

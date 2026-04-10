package pe.edu.upeu.gestionambientes.modules.inventory.domain.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(Long id) {
        super("Resource not found with id: " + id);
    }

    public ResourceNotFoundException() {
        super("Resource not found");
    }
}

package pe.edu.upeu.gestionambientes.modules.inventory.domain.exception;

public class ResourceTypeNotFoundException extends RuntimeException {
    public ResourceTypeNotFoundException(Long id) {
        super("ResourceType not found with id=" + id);
    }
}

package pe.edu.upeu.gestionambientes.modules.inventory.domain.exception;

public class StateNotFoundException extends RuntimeException {
    public StateNotFoundException(Long id) {
        super("State not found with id=" + id);
    }
}

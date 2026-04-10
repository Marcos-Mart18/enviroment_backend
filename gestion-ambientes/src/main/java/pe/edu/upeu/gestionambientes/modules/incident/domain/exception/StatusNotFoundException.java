package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class StatusNotFoundException extends RuntimeException {
    public StatusNotFoundException(Long id) {
        super("Status not found with id: " + id);
    }

    public StatusNotFoundException() {
        super("Status not found");
    }
}

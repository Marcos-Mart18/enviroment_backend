package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class SeverityNotFoundException extends RuntimeException {
    public SeverityNotFoundException(Long id) {
        super("Severity not found with id: " + id);
    }

    public SeverityNotFoundException() {
        super("Severity not found");
    }
}

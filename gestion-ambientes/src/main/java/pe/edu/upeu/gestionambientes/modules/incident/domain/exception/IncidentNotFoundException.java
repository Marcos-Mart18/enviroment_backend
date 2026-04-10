package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class IncidentNotFoundException extends RuntimeException {
    public IncidentNotFoundException(Long id) {
        super("Incident not found with id: " + id);
    }

    public IncidentNotFoundException() {
        super("Incident not found");
    }
}

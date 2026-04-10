package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class SeverityAlreadyExistsException extends RuntimeException {
    public SeverityAlreadyExistsException(String name) {
        super("Severity with name '" + name + "' already exists");
    }
}

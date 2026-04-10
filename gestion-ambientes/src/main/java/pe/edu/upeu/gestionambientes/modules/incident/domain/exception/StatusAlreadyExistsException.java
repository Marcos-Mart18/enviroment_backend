package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class StatusAlreadyExistsException extends RuntimeException {
    public StatusAlreadyExistsException(String name) {
        super("Status with name '" + name + "' already exists");
    }
}

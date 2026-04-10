package pe.edu.upeu.gestionambientes.modules.auth.domain.exception;

public class UserAlreadyExistsException extends DomainException {
    
    public UserAlreadyExistsException(String username) {
        super("User already exists with username: " + username);
    }
}

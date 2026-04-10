package pe.edu.upeu.gestionambientes.modules.auth.domain.port.output;

public interface PasswordEncoderPort {
    
    String encode(String rawPassword);
    
    boolean matches(String rawPassword, String encodedPassword);
}

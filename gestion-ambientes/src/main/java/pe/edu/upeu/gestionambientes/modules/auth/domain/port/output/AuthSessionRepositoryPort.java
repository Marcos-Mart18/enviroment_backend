package pe.edu.upeu.gestionambientes.modules.auth.domain.port.output;

import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthSession;

import java.time.LocalDateTime;
import java.util.Optional;

public interface AuthSessionRepositoryPort {
    
    AuthSession save(AuthSession authSession);
    
    Optional<AuthSession> findByToken(String token);
    
    void deleteByAuthUserId(Long userId);
    
    void deleteByToken(String token);
    
    void deleteExpiredSessions();

    void deactivateExpiredSessions();
}

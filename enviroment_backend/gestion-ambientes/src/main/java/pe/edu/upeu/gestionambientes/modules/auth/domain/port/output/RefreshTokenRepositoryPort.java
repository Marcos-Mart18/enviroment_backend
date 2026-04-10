package pe.edu.upeu.gestionambientes.modules.auth.domain.port.output;

import pe.edu.upeu.gestionambientes.modules.auth.domain.model.RefreshToken;

import java.util.Optional;

public interface RefreshTokenRepositoryPort {
    
    RefreshToken save(RefreshToken refreshToken);
    
    Optional<RefreshToken> findByRefreshToken(String token);

    Optional<RefreshToken> findActiveByRefreshToken(String token);
    
    void deleteByAuthUserId(Long userId);
    
    void deleteByRefreshToken(String token);
    
    void deleteExpiredTokens();

    void deactivateByRefreshToken(String token);

    void deactivateExpiredTokens();
}

package pe.edu.upeu.gestionambientes.modules.auth.domain.port.input;

import java.util.Map;

public interface RefreshTokenUseCase {
    
    Map<String, Object> refreshAccessToken(String refreshToken);
    
    void revokeRefreshToken(String refreshToken);
    
    void revokeAllUserTokens(Long userId);
}

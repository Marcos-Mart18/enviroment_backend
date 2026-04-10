package pe.edu.upeu.gestionambientes.modules.auth.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.auth.domain.exception.InvalidTokenException;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.RefreshToken;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.input.RefreshTokenUseCase;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.JwtServicePort;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.RefreshTokenRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.UserRepositoryPort;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class RefreshTokenService implements RefreshTokenUseCase {

    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final JwtServicePort jwtServicePort;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    @Transactional
    public Map<String, Object> refreshAccessToken(String refreshTokenValue) {
        // Buscar el refresh token
        RefreshToken refreshToken = refreshTokenRepositoryPort.findByRefreshToken(refreshTokenValue)
                .orElseThrow(() -> new InvalidTokenException("Refresh token not found"));

        if (refreshToken.isExpired()) {
            refreshTokenRepositoryPort.deleteByRefreshToken(refreshTokenValue);
            throw new InvalidTokenException("Refresh token expired");
        }

        // Nueva schema usa idAuthUser
        Long userId = refreshToken.getIdAuthUser();
        if (userId == null) {
            throw new InvalidTokenException("Refresh token not bound to a user");
        }
        
        // Buscar usuario por ID
        AuthUser user = userRepositoryPort.findById(userId)
                .orElseThrow(() -> new InvalidTokenException("User not found"));
        
        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new InvalidTokenException("User account is inactive");
        }

        // Generar nuevo access token
        String newAccessToken = jwtServicePort.generateAccessToken(user);
        
        Map<String, Object> response = new HashMap<>();
        response.put("access_token", newAccessToken);
        response.put("token_type", "Bearer");
        response.put("expires_in", jwtServicePort.getAccessTokenExpiration() / 1000);
        return response;
    }

    @Override
    @Transactional
    public void revokeRefreshToken(String refreshToken) {
        log.info("Revoking refresh token");
        refreshTokenRepositoryPort.deleteByRefreshToken(refreshToken);
    }

    @Override
    @Transactional
    public void revokeAllUserTokens(Long userId) {
        log.info("Revoking all tokens for user id: {}", userId);
        refreshTokenRepositoryPort.deleteByAuthUserId(userId);
    }
}

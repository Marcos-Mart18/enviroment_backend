package pe.edu.upeu.gestionambientes.modules.auth.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.auth.domain.exception.InvalidCredentialsException;
import pe.edu.upeu.gestionambientes.modules.auth.domain.exception.InvalidTokenException;
import pe.edu.upeu.gestionambientes.modules.auth.domain.exception.UserNotFoundException;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthSession;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.RefreshToken;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final JwtServicePort jwtServicePort;
    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final AuthSessionRepositoryPort authSessionRepositoryPort;

    @Transactional
    public Map<String, Object> login(String username, String password) {
        AuthUser user = authenticate(username, password);
        String accessToken = jwtServicePort.generateAccessToken(user);

        long expirationSeconds = jwtServicePort.getAccessTokenExpiration() / 1000;
        
        // Skip session save - la nueva schema no necesita auth_session para login básico
        // AuthSession session = AuthSession.builder()...  // commented out
        
        Map<String, Object> response = new HashMap<>();
        response.put("access_token", accessToken);
        response.put("token_type", "Bearer");
        response.put("expires_in", expirationSeconds);
        return response;
    }

    @Transactional
    public Map<String, Object> loginWithRememberMe(String username, String password) {
        AuthUser user = authenticate(username, password);
        
        // Generar access token
        String accessToken = jwtServicePort.generateAccessToken(user);
        long expirationSeconds = jwtServicePort.getAccessTokenExpiration() / 1000;
        
        // Generar refresh token
        String refreshTokenStr = jwtServicePort.generateRefreshToken(user);
        long refreshExpirationSeconds = jwtServicePort.getRefreshTokenExpiration() / 1000;
        
        // Guardar refresh token en BD
        RefreshToken refreshToken = RefreshToken.builder()
                .refreshToken(refreshTokenStr)
                .idAuthUser(user.getIdAuthUser())
                .expiryDate(java.time.LocalDateTime.now().plusSeconds(refreshExpirationSeconds))
                .isActive(true)
                .createdAt(java.time.LocalDateTime.now())
                .build();
        refreshTokenRepositoryPort.save(refreshToken);
        
        Map<String, Object> response = new HashMap<>();
        response.put("access_token", accessToken);
        response.put("refresh_token", refreshTokenStr);
        response.put("token_type", "Bearer");
        response.put("expires_in", expirationSeconds);
        return response;
    }

    @Transactional
    public Map<String, Object> refreshAccessToken(String refreshTokenStr) {
        // Buscar el refresh token
        RefreshToken rt = refreshTokenRepositoryPort.findByRefreshToken(refreshTokenStr)
                .orElseThrow(() -> new InvalidTokenException("Refresh token not found"));

        if (rt.isExpired()) {
            refreshTokenRepositoryPort.deleteByRefreshToken(refreshTokenStr);
            throw new InvalidTokenException("Refresh token expired");
        }

        // Nueva schema usa idAuthUser
        Long userId = rt.getIdAuthUser();
        if (userId == null) {
            throw new InvalidTokenException("Refresh token not bound to a user");
        }
        
        // Buscar usuario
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

    @Transactional
    public void logout(String accessToken, String refreshTokenStr) {
        // Simplified - solo invalidar el refresh token
        if (refreshTokenStr != null && !refreshTokenStr.isBlank() && !refreshTokenStr.equals("not_implemented")) {
            refreshTokenRepositoryPort.deactivateByRefreshToken(refreshTokenStr);
        }
    }

    private AuthUser authenticate(String username, String password) {
        AuthUser user = userRepositoryPort.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new InvalidCredentialsException("User account is inactive");
        }
        if (!passwordEncoderPort.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }
        return user;
    }

    public AuthUser getUserByUsername(String username) {
        return userRepositoryPort.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));
    }
}

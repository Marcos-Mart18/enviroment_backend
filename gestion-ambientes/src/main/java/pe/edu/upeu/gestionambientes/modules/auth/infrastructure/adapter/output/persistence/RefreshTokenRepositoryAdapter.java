package pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.RefreshToken;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.RefreshTokenRepositoryPort;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RefreshTokenRepositoryAdapter implements RefreshTokenRepositoryPort {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;

    @Override
    public RefreshToken save(RefreshToken refreshToken) {
        return refreshTokenJpaRepository.save(refreshToken);
    }

    @Override
    public Optional<RefreshToken> findByRefreshToken(String token) {
        return refreshTokenJpaRepository.findByRefreshToken(token);
    }

    @Override
    public Optional<RefreshToken> findActiveByRefreshToken(String token) {
        return refreshTokenJpaRepository.findActiveByRefreshToken(token);
    }

    @Override
    @Transactional
    public void deleteByAuthUserId(Long userId) {
        // Cambiado - nueva schema usa deleteByIdAuthUser
        refreshTokenJpaRepository.deleteByIdAuthUser(userId);
    }

    @Override
    @Transactional
    public void deleteByRefreshToken(String token) {
        refreshTokenJpaRepository.deleteByRefreshToken(token);
    }

    @Override
    @Transactional
    public void deleteExpiredTokens() {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(24);
        refreshTokenJpaRepository.deleteExpiredTokens(cutoff);
    }

    @Override
    @Transactional
    public void deactivateByRefreshToken(String token) {
        refreshTokenJpaRepository.deactivateByRefreshToken(token, LocalDateTime.now());
    }

    @Override
    @Transactional
    public void deactivateExpiredTokens() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime cutoff = now.minusHours(24);
        refreshTokenJpaRepository.deactivateExpiredTokens(now, cutoff);
    }
}

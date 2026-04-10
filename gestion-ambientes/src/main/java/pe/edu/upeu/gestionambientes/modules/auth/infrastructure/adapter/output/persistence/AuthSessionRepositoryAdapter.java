package pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthSession;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.output.AuthSessionRepositoryPort;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AuthSessionRepositoryAdapter implements AuthSessionRepositoryPort {

    private final AuthSessionJpaRepository authSessionJpaRepository;

    @Override
    public AuthSession save(AuthSession authSession) {
        return authSessionJpaRepository.save(authSession);
    }

    @Override
    public Optional<AuthSession> findByToken(String token) {
        return authSessionJpaRepository.findByToken(token);
    }

    @Override
    @Transactional
    public void deleteByAuthUserId(Long userId) {
        // Cambiado - nueva schema usa columna simple idAuthUser
        authSessionJpaRepository.deleteByIdAuthUser(userId);
    }

    @Override
    @Transactional
    public void deleteByToken(String token) {
        authSessionJpaRepository.deleteByToken(token);
    }

    @Override
    @Transactional
    public void deleteExpiredSessions() {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(24);
        authSessionJpaRepository.deleteExpiredSessions(cutoff);
    }

    @Override
    @Transactional
    public void deactivateExpiredSessions() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime cutoff = now.minusHours(24);
        authSessionJpaRepository.deactivateExpiredSessions(now, cutoff);
    }
}

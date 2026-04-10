package pe.edu.upeu.gestionambientes.contracts.auth;

import pe.edu.upeu.gestionambientes.contracts.dto.AuthUserSummary;
import pe.edu.upeu.gestionambientes.contracts.dto.AuthUserSummary.RoleSummary;

import java.util.Optional;
import java.util.Set;

/**
 * Shared authentication gateway used by downstream modules once they run inside the
 * same Spring Boot context. All methods intentionally avoid implementation details
 * so that providers can either wire in local services or leave Feign adapters in
 * place during the static-only migration window.
 */
public interface AuthFacade {

    /**
     * Resolves a simplified user projection based on the username that controllers
     * already expose through their DTO layer.
     */
    Optional<AuthUserSummary> findUserByUsername(String username);

    /**
     * Validates the JWT token structure and returns the granted authorities that
     * other modules need to enforce coarse-grained permissions.
     */
    Optional<Set<RoleSummary>> validateToken(String jwtToken);
}

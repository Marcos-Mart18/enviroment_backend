package pe.edu.upeu.gestionambientes.contracts.user;

import pe.edu.upeu.gestionambientes.contracts.dto.UserProfileSummary;

import java.util.List;
import java.util.Optional;

/**
 * Lightweight abstraction for the user catalog so every controller inside the
 * monolith can request basic identity data without reaching across HTTP
 * boundaries.
 */
public interface UserDirectoryFacade {

    Optional<UserProfileSummary> findById(Long id);

    Optional<UserProfileSummary> findByDocumentNumber(String documentNumber);

    List<UserProfileSummary> listActiveUsers();
}

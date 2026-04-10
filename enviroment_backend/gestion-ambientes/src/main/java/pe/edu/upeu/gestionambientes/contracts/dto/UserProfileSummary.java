package pe.edu.upeu.gestionambientes.contracts.dto;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Lightweight projection of the user aggregate consumed by other modules. It
 * intentionally leaves plenty of TODO markers so individual bounded contexts can
 * extend it as they document additional requirements during the migration.
 */
public record UserProfileSummary(
        Long id,
        String documentNumber,
        String fullName,
        Boolean active,
        Set<String> roles
) {

    public UserProfileSummary {
        Objects.requireNonNull(fullName, "fullName is required to present UI labels");
        roles = roles == null ? Collections.emptySet() : Collections.unmodifiableSet(new LinkedHashSet<>(roles));
    }
}

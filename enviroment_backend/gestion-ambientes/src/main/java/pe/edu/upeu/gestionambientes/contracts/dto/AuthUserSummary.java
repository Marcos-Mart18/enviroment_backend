package pe.edu.upeu.gestionambientes.contracts.dto;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Minimal projection of the auth user record shared between modules. Only structural
 * details are provided here because the migration runs in static-only mode and
 * no runtime validation is executed yet.
 */
public record AuthUserSummary(
        Long id,
        String username,
        Boolean active,
        Long userProfileId,
        Set<RoleSummary> roles
) {

    public AuthUserSummary {
        roles = roles == null ? Collections.emptySet() : Collections.unmodifiableSet(new LinkedHashSet<>(roles));
    }

    public record RoleSummary(Long id, String name) {
        public RoleSummary {
            Objects.requireNonNull(name, "Role name is required to document granted authorities");
        }
    }
}

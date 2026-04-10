package pe.edu.upeu.gestionambientes.contracts.dto;

import java.util.List;

/**
 * High-level representation of a course. It is purposely tiny: the actual fields
 * will be finalized during later phases when controllers are migrated into the
 * monolith runtime.
 */
public record CourseOutline(
        Long id,
        String code,
        String name,
        Integer creditHours,
        List<String> coordinatorNames
) {
}

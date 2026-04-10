package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.mapper;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Catalog of conflict reason codes to human-readable Spanish messages.
 * Maps Rust engine ReasonCode strings to user-facing diagnostics.
 */
public class ConflictReasonCatalog {

    /**
     * Mapping from ReasonCode (machine-readable) to Spanish description.
     * These messages are displayed in the secretary UI for conflict diagnosis.
     */
    public static final Map<String, String> MESSAGES;

    static {
        Map<String, String> messages = new HashMap<>();

        // Capacity constraints
        messages.put("NO_CAPACITY_SPACE",
                "No existe aula con capacidad suficiente para el grupo. " +
                "Se requiere una sala para " +
                "al menos {capacity} estudiantes, pero no hay disponible.");

        // Time window constraints
        messages.put("DAY_WINDOW_TOO_SMALL",
                "La ventana disponible del día es menor que la duración total del bloque. " +
                "El docente tiene disponibilidad limitada que no cubre las horas requeridas.");

        // Space collision
        messages.put("SPACE_COLLISION_MAX_RETRIES",
                "El aula estuvo ocupada continuamente durante todos los reintentos. " +
                "No fue posible encontrar un espacio libre compatible.");

        // Teacher collision
        messages.put("TEACHER_COLLISION_MAX_RETRIES",
                "El docente tiene conflicto de horario con otro curso asignado. " +
                "Se alcanzó el límite de reintentos para resolver el conflicto.");

        // Generic slot availability
        messages.put("NO_FREE_SLOT",
                "No se encontró ningún slot disponible que cumpla todas las restricciones. " +
                "La combinación de restricciones (capacidad, disponibilidad, docente, aula) es infeasible.");

        // Pinned placement conflict
        messages.put("PINNED_CONFLICT",
                "Una clase fijada colisiona con otra clase fijada. " +
                "Error de datos: los horarios pre-asignados tienen conflicto irreconciliable.");

        // Anti-gap policy conflict (Phase 3)
        messages.put("STUDENT_GAP_VIOLATION",
                "Incumple la política de continuidad de horarios para estudiantes. " +
                "El grupo requiere cero espacios entre clases consecutivas.");

        // Generic fallback
        messages.put("UNKNOWN",
                "Razón desconocida. No se pudo asignar el curso.");

        MESSAGES = Collections.unmodifiableMap(messages);
    }

    /**
     * Get Spanish message for a reason code.
     * Returns a generic message if the code is not found in the catalog.
     *
     * @param reasonCode The ReasonCode from Rust (e.g., "NO_CAPACITY_SPACE")
     * @return Spanish description, or generic message if not found
     */
    public static String getMessage(String reasonCode) {
        if (reasonCode == null || reasonCode.isEmpty()) {
            return MESSAGES.get("UNKNOWN");
        }

        return MESSAGES.getOrDefault(reasonCode, MESSAGES.get("UNKNOWN"));
    }

    /**
     * Get list of all known reason codes.
     */
    public static java.util.Set<String> getAllCodes() {
        return MESSAGES.keySet();
    }
}

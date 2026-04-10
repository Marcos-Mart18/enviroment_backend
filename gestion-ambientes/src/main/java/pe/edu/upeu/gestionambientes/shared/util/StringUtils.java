package pe.edu.upeu.gestionambientes.shared.util;

/**
 * Utilidad para normalizar strings en toda la aplicación.
 * Centraliza operaciones como trim para evitar duplicación y garantizar consistencia.
 */
public final class StringUtils {

    private StringUtils() {
        // Clase de utilidad: no instanciar
    }

    /**
     * Normaliza un string: elimina espacios al inicio y final.
     *
     * @param value el valor a normalizar (puede ser null)
     * @return el valor trimmed, o null si el input era null
     */
    public static String normalize(String value) {
        return value == null ? null : value.trim();
    }

    /**
     * Normaliza un string y lo convierte a mayúsculas.
     *
     * @param value el valor a normalizar (puede ser null)
     * @return el valor trimmed y en mayúsculas, o null si el input era null
     */
    public static String normalizeUpper(String value) {
        return value == null ? null : value.trim().toUpperCase();
    }

    /**
     * Verifica si un string está en blanco (null o solo espacios).
     *
     * @param value el valor a verificar
     * @return true si está en blanco, false en caso contrario
     */
    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Verifica si un string no está en blanco.
     *
     * @param value el valor a verificar
     * @return true si no está en blanco, false en caso contrario
     */
    public static boolean isNotBlank(String value) {
        return !isBlank(value);
    }
}

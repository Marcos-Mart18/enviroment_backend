package pe.edu.upeu.gestionambientes.modules.course.utils;

public enum ErrorCatalog {

    ACADEMIC_CATALOG_NOT_FOUND("ERR_CATALOG_001", "Registro del catálogo académico no encontrado."),
    COURSE_NOT_FOUND("ERR_COURSE_001", "Curso no encontrado."),
    GROUP_NOT_FOUND("ERR_GROUP_001", "Grupo no encontrado."),
    TEACHER_NOT_FOUND("ERR_TEACHER_001", "Docente no encontrado."),
    COURSE_ASSIGNMENT_NOT_FOUND("ERR_COURSE_ASSIGNMENT_001", "Asignación de curso no encontrada."),
    INVALID_REQUEST("ERR_REQ_001", "Parámetros de solicitud inválidos."),
    INVALID_ACADEMIC_CATALOG("ERR_CATALOG_002", "La unidad académica no es válida en el catálogo."),
    ACADEMIC_CATALOG_IN_USE("ERR_CATALOG_003", "La unidad académica está en uso y no puede eliminarse ni desactivarse."),
    RESOURCE_CONFLICT("ERR_CONFLICT_001", "El recurso ya existe o viola una restricción única."),
    GENERIC_ERROR("ERR_GEN_001", "Ocurrió un error inesperado.");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}

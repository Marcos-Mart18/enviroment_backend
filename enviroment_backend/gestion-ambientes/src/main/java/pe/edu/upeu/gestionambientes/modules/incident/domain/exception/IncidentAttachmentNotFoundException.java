package pe.edu.upeu.gestionambientes.modules.incident.domain.exception;

public class IncidentAttachmentNotFoundException extends RuntimeException {
    public IncidentAttachmentNotFoundException(Long id) {
        super("IncidentAttachment not found with id: " + id);
    }

    public IncidentAttachmentNotFoundException() {
        super("IncidentAttachment not found");
    }
}

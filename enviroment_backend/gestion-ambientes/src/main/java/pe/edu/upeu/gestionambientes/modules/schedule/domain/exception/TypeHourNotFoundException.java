package pe.edu.upeu.gestionambientes.modules.schedule.domain.exception;

public class TypeHourNotFoundException extends RuntimeException {
    public TypeHourNotFoundException(Long id) {
        super("TypeHour not found with id: " + id);
    }

    public TypeHourNotFoundException() {
        super("TypeHour not found");
    }
}

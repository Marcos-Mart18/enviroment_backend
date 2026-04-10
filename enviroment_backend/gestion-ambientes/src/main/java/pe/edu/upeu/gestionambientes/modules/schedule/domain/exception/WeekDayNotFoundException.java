package pe.edu.upeu.gestionambientes.modules.schedule.domain.exception;

public class WeekDayNotFoundException extends RuntimeException {
    public WeekDayNotFoundException(Long id) {
        super("WeekDay not found with id: " + id);
    }

    public WeekDayNotFoundException() {
        super("WeekDay not found");
    }
}

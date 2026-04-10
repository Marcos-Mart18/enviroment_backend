package pe.edu.upeu.gestionambientes.modules.schedule.domain.exception;

public class ScheduleNotFoundException extends RuntimeException {
    public ScheduleNotFoundException(Long id) {
        super("Schedule not found with id: " + id);
    }

    public ScheduleNotFoundException() {
        super("Schedule not found");
    }
}

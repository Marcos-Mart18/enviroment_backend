package pe.edu.upeu.gestionambientes.modules.schedule.domain.exception;

public class ScheduleAssignmentNotFoundException extends RuntimeException {
    public ScheduleAssignmentNotFoundException(Long id) {
        super("ScheduleAssignment not found with id: " + id);
    }

    public ScheduleAssignmentNotFoundException() {
        super("ScheduleAssignment not found");
    }
}

package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.ScheduleAssignment;

import java.util.List;
import java.util.Optional;

public interface ScheduleAssignmentRepositoryPort {
    ScheduleAssignment save(ScheduleAssignment scheduleAssignment);
    Optional<ScheduleAssignment> findById(Long id);
    List<ScheduleAssignment> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}

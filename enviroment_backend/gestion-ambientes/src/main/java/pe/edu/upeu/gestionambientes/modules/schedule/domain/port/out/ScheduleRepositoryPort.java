package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.Schedule;

import java.util.List;
import java.util.Optional;

public interface ScheduleRepositoryPort {
    Schedule save(Schedule schedule);
    Optional<Schedule> findById(Long id);
    List<Schedule> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}

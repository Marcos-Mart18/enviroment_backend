package pe.edu.upeu.gestionambientes.contracts.schedule;

import pe.edu.upeu.gestionambientes.contracts.dto.ScheduleSlot;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines schedule lookups that other modules (course, inventory, incident)
 * require. The methods remain intentionally high-level until the monolith wiring
 * can replace Feign clients with direct bean injections.
 */
public interface ScheduleOrchestratorFacade {

    List<ScheduleSlot> findSlotsForCourse(Long courseId);

    List<ScheduleSlot> findSlotsByDay(LocalDate day);
}

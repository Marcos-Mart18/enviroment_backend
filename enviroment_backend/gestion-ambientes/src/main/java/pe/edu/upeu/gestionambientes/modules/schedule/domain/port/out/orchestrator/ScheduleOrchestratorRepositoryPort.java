package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.orchestrator;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Output port for orchestrator data access.
 * Defines queries and mutations needed by ScheduleOrchestratorService.
 */
public interface ScheduleOrchestratorRepositoryPort {

    /**
     * Find all unassigned course assignments for a given school.
     */
    List<CourseAssignment> findUnassignedCourses(Long idProfessionalSchool);

    /**
     * Find all teacher availability records.
     */
    List<TeacherAvailability> findAllTeacherAvailabilities();

    /**
     * Find all academic spaces.
     */
    List<AcademicSpace> findAllAcademicSpaces();

    /**
     * Find the scheduling policy for a given school.
     */
    Optional<FacultyPolicy> findPolicyBySchool(Long idProfessionalSchool);

    /**
     * Build a map of group ID → group capacity for best-fit room packing.
     */
    Map<Long, Integer> findGroupCapacities(List<CourseAssignment> assignments);

    /**
     * Save a schedule record (from a ScheduledBlock proto result).
     */
    void saveSchedule(Schedule schedule);

    /**
     * Mark course assignments as assigned.
     */
    void markCoursesAssigned(List<Long> idCourseAssignments);

    /**
     * Save an unresolved conflict record.
     */
    void saveConflict(Long idCourseAssignment, String conflictType, String conflictDescription);
}

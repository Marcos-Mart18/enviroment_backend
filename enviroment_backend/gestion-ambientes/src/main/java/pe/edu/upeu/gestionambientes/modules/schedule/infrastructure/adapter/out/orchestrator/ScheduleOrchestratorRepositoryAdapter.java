package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.orchestrator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.orchestrator.ScheduleOrchestratorRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.*;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.*;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.AcademicSpacePersistancePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.GroupPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Adapter that implements ScheduleOrchestratorRepositoryPort.
 * Delegates to existing JPA repositories.
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class ScheduleOrchestratorRepositoryAdapter implements ScheduleOrchestratorRepositoryPort {

    private final CourseAssignmentJpaRepository courseAssignmentRepo;
    private final TeacherAvailabilityJpaRepository teacherAvailabilityRepo;
    private final FacultyPolicyJpaRepository facultyPolicyRepo;
    private final ScheduleJpaRepository scheduleRepo;
    private final ScheduleConflictJpaRepository conflictRepo;
    private final AcademicSpacePersistancePort academicSpacePort;
    private final GroupPersistencePort groupPort;

    @Override
    public List<CourseAssignment> findUnassignedCourses(Long idProfessionalSchool) {
        log.debug("Querying unassigned courses for school: {}", idProfessionalSchool);
        // Use custom JPQL query that filters by professional school
        return courseAssignmentRepo.findUnassignedByProfessionalSchool(idProfessionalSchool).stream()
                .map(this::entityToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherAvailability> findAllTeacherAvailabilities() {
        log.debug("Fetching all teacher availabilities");
        return teacherAvailabilityRepo.findAll().stream()
                .map(this::availabilityEntityToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AcademicSpace> findAllAcademicSpaces() {
        log.debug("Fetching all academic spaces");
        return academicSpacePort.findAll().stream()
                .map(this::environmentSpaceToScheduleSpace)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<FacultyPolicy> findPolicyBySchool(Long idProfessionalSchool) {
        log.debug("Fetching policy for school: {}", idProfessionalSchool);
        return facultyPolicyRepo.findAll().stream()
                .filter(e -> e.getIdProfessionalSchool() != null && e.getIdProfessionalSchool().equals(idProfessionalSchool.intValue()))
                .findFirst()
                .map(this::policyEntityToDomain);
    }

    @Override
    public Map<Long, Integer> findGroupCapacities(List<CourseAssignment> assignments) {
        log.debug("Building group capacity map for {} assignments", assignments.size());
        // Get all groups and build a map
        Set<Long> groupIds = assignments.stream()
                .map(CourseAssignment::getIdGroup)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        return groupPort.findAll().stream()
                .filter(g -> groupIds.contains(g.getIdGroup()))
                .collect(Collectors.toMap(Group::getIdGroup, Group::getCapacity));
    }

    @Override
    public void saveSchedule(Schedule schedule) {
        log.debug("Persisting schedule for assignment: {}", schedule.getIdCourseAssignment());
        ScheduleEntity entity = domainToScheduleEntity(schedule);
        scheduleRepo.save(entity);
    }

    @Override
    public void markCoursesAssigned(List<Long> idCourseAssignments) {
        log.debug("Marking {} courses as assigned", idCourseAssignments.size());
        // Find all matching course assignments and update is_assigned = true
        List<CourseAssignmentEntity> entities = courseAssignmentRepo.findAll().stream()
                .filter(e -> idCourseAssignments.contains(e.getIdCourseAssignment()))
                .collect(Collectors.toList());
        for (CourseAssignmentEntity entity : entities) {
            entity.setIsAssigned(true);
            courseAssignmentRepo.save(entity);
        }
    }

    @Override
    public void saveConflict(Long idCourseAssignment, String conflictType, String conflictDescription) {
        log.debug("Saving conflict for course assignment {} ({})", idCourseAssignment, conflictType);
        ScheduleConflictEntity conflict = ScheduleConflictEntity.builder()
                .idCourseAssignment(idCourseAssignment)
                .conflictType(conflictType)
                .conflictDescription(conflictDescription)
                .createdAt(LocalDateTime.now())
                .build();
        conflictRepo.save(conflict);
    }

    // ─────────────────────────────────────────────
    // Mappers (temporary; ideally use MapStruct)
    // ─────────────────────────────────────────────

    private CourseAssignment entityToDomain(CourseAssignmentEntity entity) {
        return CourseAssignment.builder()
                .idCourseAssignment(entity.getIdCourseAssignment())
                .idCourse(entity.getIdCourse())
                .idTeacher(entity.getIdTeacher())
                .idGroup(entity.getIdGroup())
                .idAcademicSpace(entity.getIdAcademicSpace())
                .totalHours(entity.getTotalHours())
                .assignedHours(entity.getAssignedHours())
                .isSplittable(entity.getIsSplittable())
                .splitHours(entity.getSplitHours())
                .priority(entity.getPriority())
                .isAssigned(entity.getIsAssigned())
                .assignedAt(entity.getAssignedAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    private TeacherAvailability availabilityEntityToDomain(TeacherAvailabilityEntity entity) {
        return TeacherAvailability.builder()
                .idAvailability(entity.getIdAvailability())
                .idTeacher(entity.getIdTeacher())
                .idWeekDay(entity.getIdWeekDay())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .isAvailable(entity.getIsAvailable())
                .build();
    }

    private FacultyPolicy policyEntityToDomain(FacultyPolicyEntity entity) {
        return FacultyPolicy.builder()
                .idFacultyPolicy(entity.getIdFacultyPolicy())
                .idProfessionalSchool(entity.getIdProfessionalSchool())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .travelMarginMinutes(entity.getTravelMarginMinutes())
                .maxHoursPerDay(entity.getMaxHoursPerDay())
                .maxConsecutiveHours(entity.getMaxConsecutiveHours())
                .allowSplit(entity.getAllowSplit())
                .minHoursAvailableMargin(entity.getMinHoursAvailableMargin())
                .isActive(entity.getIsActive())
                .build();
    }

    private ScheduleEntity domainToScheduleEntity(Schedule schedule) {
        ScheduleEntity entity = new ScheduleEntity();
        entity.setIdCourseAssignment(schedule.getIdCourseAssignment());
        entity.setIdAcademicSpace(schedule.getIdAcademicSpace());
        entity.setIdWeekDay(schedule.getIdWeekDay());
        entity.setStartTime(schedule.getStartTime());
        entity.setEndTime(schedule.getEndTime());
        entity.setIdTypeHour(schedule.getIdTypeHour());
        entity.setIsActive(schedule.getIsActive() != null ? schedule.getIsActive() : true);
        entity.setIsLocked(schedule.getIsLocked() != null ? schedule.getIsLocked() : false);
        entity.setStatus(schedule.getStatus() != null ? schedule.getStatus() : "BORRADOR");
        return entity;
    }

    /**
     * Convert an environment module AcademicSpace to a schedule module AcademicSpace.
     */
    private AcademicSpace environmentSpaceToScheduleSpace(
            pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace envSpace) {
        Long idBuilding = null;
        Long idFloor = null;

        if (envSpace.getFloor() != null) {
            idFloor = envSpace.getFloor().getIdFloor();
            if (envSpace.getFloor().getBuilding() != null) {
                idBuilding = envSpace.getFloor().getBuilding().getIdBuilding();
            }
        }

        return AcademicSpace.builder()
                .idAcademicSpace(envSpace.getIdAcademicSpace())
                .capacity(envSpace.getCapacity())
                .idBuilding(idBuilding)
                .idFloor(idFloor)
                .build();
    }
}

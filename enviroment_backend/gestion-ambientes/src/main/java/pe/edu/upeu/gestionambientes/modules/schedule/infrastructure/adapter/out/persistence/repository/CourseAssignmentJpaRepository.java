package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.CourseAssignmentEntity;

import java.util.List;

public interface CourseAssignmentJpaRepository extends JpaRepository<CourseAssignmentEntity, Long> {
    List<CourseAssignmentEntity> findByIsAssignedFalse();

    /**
     * Find all unassigned course assignments.
     * Note: The current schema doesn't have a direct FK path from course_assignment to professional_school.
     * The caller (orchestrator) is responsible for filtering by school if needed.
     */
    @Query(value = "SELECT ca.* FROM course_assignment ca WHERE ca.is_assigned = false", nativeQuery = true)
    List<CourseAssignmentEntity> findUnassignedByProfessionalSchool(@Param("idSchool") Long idSchool);
}
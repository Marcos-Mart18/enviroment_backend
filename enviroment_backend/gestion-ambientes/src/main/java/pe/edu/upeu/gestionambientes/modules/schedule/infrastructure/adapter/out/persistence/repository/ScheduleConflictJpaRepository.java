package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.ScheduleConflictEntity;

import java.util.List;

/**
 * JPA repository for schedule conflict persistence.
 */
public interface ScheduleConflictJpaRepository extends JpaRepository<ScheduleConflictEntity, Long> {
    List<ScheduleConflictEntity> findByIdCourseAssignment(Long idCourseAssignment);
}

package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.CourseAssignmentEntity;

import java.util.List;

public interface CourseAssignmentJpaRepository extends JpaRepository<CourseAssignmentEntity, Long> {
    List<CourseAssignmentEntity> findByIsAssignedFalse();
}
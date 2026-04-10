package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.ScheduleAssignmentEntity;

@Repository
public interface ScheduleAssignmentJpaRepository extends JpaRepository<ScheduleAssignmentEntity, Long> {
}

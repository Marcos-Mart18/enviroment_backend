package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.TeacherAvailabilityEntity;

public interface TeacherAvailabilityJpaRepository extends JpaRepository<TeacherAvailabilityEntity, Long> {
}
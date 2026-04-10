package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyPolicyEntity;

public interface FacultyPolicyJpaRepository extends JpaRepository<FacultyPolicyEntity, Long> {
}
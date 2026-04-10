package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.StateEntity;

public interface EnvironmentStateRepository extends JpaRepository<StateEntity, Long> {
}

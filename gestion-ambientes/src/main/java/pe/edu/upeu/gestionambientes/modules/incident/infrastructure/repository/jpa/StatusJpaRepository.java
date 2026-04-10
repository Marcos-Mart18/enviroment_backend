package pe.edu.upeu.gestionambientes.modules.incident.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.incident.domain.model.Status;

public interface StatusJpaRepository extends JpaRepository<Status, Long> {
    boolean existsByName(String name);
}

package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.StateEntity;

public interface InventoryStateRepository extends JpaRepository<StateEntity, Long> {
}

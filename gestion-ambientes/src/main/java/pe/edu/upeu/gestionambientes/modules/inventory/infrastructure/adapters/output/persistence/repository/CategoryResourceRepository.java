package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.CategoryResourceEntity;

import java.util.List;

public interface CategoryResourceRepository extends JpaRepository<CategoryResourceEntity, Long> {
    List<CategoryResourceEntity> findByIsActive(Boolean isActive);
}

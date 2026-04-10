package pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.CategoryResource;

import java.util.List;
import java.util.Optional;

public interface CategoryResourcePersistencePort {
    Optional<CategoryResource> findById(Long id);
    List<CategoryResource> findAll();
    List<CategoryResource> findByIsActive(Boolean isActive);
    CategoryResource save(CategoryResource categoryResource);
    void deleteById(Long id);
}

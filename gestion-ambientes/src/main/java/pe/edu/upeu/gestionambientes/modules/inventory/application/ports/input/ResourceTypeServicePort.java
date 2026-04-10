package pe.edu.upeu.gestionambientes.modules.inventory.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.ResourceType;

import java.util.List;

public interface ResourceTypeServicePort {
    ResourceType findById(Long id);
    List<ResourceType> findAll();
    List<ResourceType> findActive();
    List<ResourceType> findByCategoryId(Long categoryId);
    ResourceType save(ResourceType resourceType);
    ResourceType update(Long id, ResourceType resourceType);
    void deleteById(Long id);
}

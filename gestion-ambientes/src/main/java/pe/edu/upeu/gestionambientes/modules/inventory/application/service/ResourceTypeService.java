package pe.edu.upeu.gestionambientes.modules.inventory.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.input.ResourceTypeServicePort;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.ResourceTypePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.exception.ResourceTypeNotFoundException;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.ResourceType;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceTypeService implements ResourceTypeServicePort {

    private final ResourceTypePersistencePort persistencePort;

    @Override
    @Transactional(readOnly = true)
    public ResourceType findById(Long id) {
        return persistencePort.findById(id).orElseThrow(() -> new ResourceTypeNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findActive() {
        return persistencePort.findByIsActive(true);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findByCategoryId(Long categoryId) {
        return persistencePort.findByCategoryId(categoryId);
    }

    @Override
    @Transactional
    public ResourceType save(ResourceType resourceType) {
        return persistencePort.save(resourceType);
    }

    @Override
    @Transactional
    public ResourceType update(Long id, ResourceType resourceType) {
        ResourceType existing = findById(id);
        existing.setName(resourceType.getName());
        existing.setIsActive(resourceType.getIsActive());
        existing.setIdCategoryResource(resourceType.getIdCategoryResource());
        return persistencePort.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        persistencePort.deleteById(id);
    }
}

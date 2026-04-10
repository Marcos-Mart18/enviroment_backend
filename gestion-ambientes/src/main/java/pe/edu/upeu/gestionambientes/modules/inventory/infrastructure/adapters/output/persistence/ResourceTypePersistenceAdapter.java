package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.ResourceTypePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.ResourceType;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.ResourceTypeEntity;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper.ResourceTypePersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository.ResourceTypeRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResourceTypePersistenceAdapter implements ResourceTypePersistencePort {

    private final ResourceTypeRepository repository;
    private final ResourceTypePersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<ResourceType> findById(Long id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findByIsActive(Boolean isActive) {
        return mapper.toModelList(repository.findByIsActive(isActive));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceType> findByCategoryId(Long categoryId) {
        return mapper.toModelList(repository.findByIdCategoryResource(categoryId));
    }

    @Override
    @Transactional
    public ResourceType save(ResourceType resourceType) {
        ResourceTypeEntity entity = mapper.toEntity(resourceType);
        ResourceTypeEntity saved = repository.save(entity);
        return mapper.toModel(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

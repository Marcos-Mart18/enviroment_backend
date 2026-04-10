package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.CategoryResourcePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.CategoryResource;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.CategoryResourceEntity;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper.CategoryResourcePersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository.CategoryResourceRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CategoryResourcePersistenceAdapter implements CategoryResourcePersistencePort {

    private final CategoryResourceRepository repository;
    private final CategoryResourcePersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoryResource> findById(Long id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResource> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResource> findByIsActive(Boolean isActive) {
        return mapper.toModelList(repository.findByIsActive(isActive));
    }

    @Override
    @Transactional
    public CategoryResource save(CategoryResource categoryResource) {
        CategoryResourceEntity entity = mapper.toEntity(categoryResource);
        CategoryResourceEntity saved = repository.save(entity);
        return mapper.toModel(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

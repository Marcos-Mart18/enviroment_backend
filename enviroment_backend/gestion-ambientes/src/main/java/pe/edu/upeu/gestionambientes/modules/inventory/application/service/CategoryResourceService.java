package pe.edu.upeu.gestionambientes.modules.inventory.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.input.CategoryResourceServicePort;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.CategoryResourcePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.exception.CategoryResourceNotFoundException;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.CategoryResource;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryResourceService implements CategoryResourceServicePort {

    private final CategoryResourcePersistencePort persistencePort;

    @Override
    @Transactional(readOnly = true)
    public CategoryResource findById(Long id) {
        return persistencePort.findById(id).orElseThrow(() -> new CategoryResourceNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResource> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResource> findActive() {
        return persistencePort.findByIsActive(true);
    }

    @Override
    @Transactional
    public CategoryResource save(CategoryResource categoryResource) {
        return persistencePort.save(categoryResource);
    }

    @Override
    @Transactional
    public CategoryResource update(Long id, CategoryResource categoryResource) {
        CategoryResource existing = findById(id);
        existing.setName(categoryResource.getName());
        existing.setIsActive(categoryResource.getIsActive());
        return persistencePort.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        persistencePort.deleteById(id);
    }
}

package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.ResourcePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.Resource;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper.ResourcePersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository.ResourceRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResourcePersistenceAdapter implements ResourcePersistencePort {

    private final ResourceRepository repository;
    private final ResourcePersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<Resource> findById(Long id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resource> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resource> findByTypeId(Long typeId) {
        return mapper.toModelList(repository.findByIdResourceType(typeId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resource> findByStateId(Long stateId) {
        return mapper.toModelList(repository.findByIdState(stateId));
    }

    @Override
    @Transactional
    public Resource save(Resource resource) {
        var saved = repository.save(mapper.toEntity(resource));
        return mapper.toModel(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

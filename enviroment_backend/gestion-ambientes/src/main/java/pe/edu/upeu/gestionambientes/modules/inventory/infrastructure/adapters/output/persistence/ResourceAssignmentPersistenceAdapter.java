package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.ResourceAssignmentPersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.ResourceAssignment;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper.ResourceAssignmentPersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository.ResourceAssignmentRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResourceAssignmentPersistenceAdapter implements ResourceAssignmentPersistencePort {

    private final ResourceAssignmentRepository repository;
    private final ResourceAssignmentPersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<ResourceAssignment> findById(Long id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findByResourceId(Long resourceId) {
        return mapper.toModelList(repository.findByIdResource(resourceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findByAcademicSpaceId(Long academicSpaceId) {
        return mapper.toModelList(repository.findByIdAcademicSpace(academicSpaceId));
    }

    @Override
    @Transactional
    public ResourceAssignment save(ResourceAssignment resourceAssignment) {
        var saved = repository.save(mapper.toEntity(resourceAssignment));
        return mapper.toModel(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

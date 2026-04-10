package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.GroupPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.GroupEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper.GroupPersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository.GroupRepository;

import java.util.List;
import java.util.Optional;

@Component
public class GroupPersistenceAdapter implements GroupPersistencePort {

    private final GroupRepository repository;
    private final GroupPersistenceMapper mapper;

    public GroupPersistenceAdapter(GroupRepository repository, GroupPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Group> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Group> findAll() {
        return mapper.toDomainList(repository.findAll());
    }

    @Override
    public Group save(Group group) {
        // JPA detecta si es INSERT (id=null) o UPDATE (id!=null)
        return mapper.toDomain(repository.save(mapper.toEntity(group)));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

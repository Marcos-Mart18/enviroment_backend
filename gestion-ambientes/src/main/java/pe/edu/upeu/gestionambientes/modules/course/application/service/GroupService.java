package pe.edu.upeu.gestionambientes.modules.course.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.GroupServicePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.GroupPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.GroupNotFoundException;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.shared.util.StringUtils;

import java.util.List;

@Service
public class GroupService implements GroupServicePort {

    private final GroupPersistencePort persistencePort;

    public GroupService(GroupPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    @Transactional(readOnly = true)
    public Group findById(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(GroupNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Group> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional
    public Group save(Group group) {
        normalize(group);
        validate(group);
        return persistencePort.save(group);
    }

    @Override
    @Transactional
    public Group update(Long id, Group group) {
        return persistencePort.findById(id)
                .map(savedGroup -> {
                    normalize(group);
                    validate(group);
                    savedGroup.setGroupNumber(group.getGroupNumber());
                    savedGroup.setCapacity(group.getCapacity());
                    // idCycle removed - no cycle table in new schema
                    return persistencePort.save(savedGroup);
                })
                .orElseThrow(GroupNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (persistencePort.findById(id).isEmpty()) {
            throw new GroupNotFoundException();
        }
        persistencePort.deleteById(id);
    }

    private void validate(Group group) {
        if (!group.hasCapacity()) {
            throw new IllegalArgumentException("La capacidad del grupo debe ser mayor que cero.");
        }
        // idCycle validation removed - no cycle table in new schema
    }

    private void normalize(Group group) {
        group.setGroupNumber(StringUtils.normalize(group.getGroupNumber()));
    }
}
package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.StatePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.StateEntity;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper.StatePersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository.InventoryStateRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class StatePersistenceAdapter implements StatePersistencePort {

    private final InventoryStateRepository repository;
    private final StatePersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<State> findById(Long id) {
        return repository.findById(id).map(mapper::toState);
    }

    @Override
    @Transactional(readOnly = true)
    public List<State> findAll() {
        return mapper.toStateList(repository.findAll());
    }

    @Override
    @Transactional
    public State save(State state) {
        StateEntity entity = mapper.toStateEntity(state);
        StateEntity saved = repository.save(entity);
        return mapper.toState(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

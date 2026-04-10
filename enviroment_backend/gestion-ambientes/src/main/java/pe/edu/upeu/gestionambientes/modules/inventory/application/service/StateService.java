package pe.edu.upeu.gestionambientes.modules.inventory.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.input.StateServicePort;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.StatePersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.exception.StateNotFoundException;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.State;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StateService implements StateServicePort {

    private final StatePersistencePort persistencePort;

    @Override
    @Transactional(readOnly = true)
    public State findById(Long id) {
        return persistencePort.findById(id).orElseThrow(() -> new StateNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<State> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional
    public State save(State state) {
        return persistencePort.save(state);
    }

    @Override
    @Transactional
    public State update(Long id, State state) {
        State existing = findById(id);
        existing.setName(state.getName());
        existing.setIsActive(state.getIsActive());
        return persistencePort.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        persistencePort.deleteById(id);
    }
}

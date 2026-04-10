package pe.edu.upeu.gestionambientes.modules.environment.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.StateServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.StatePersistancePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.exception.StateNotFoundException;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StateService implements StateServicePort {
    private final StatePersistancePort statePersistancePort;

    @Override
    @Transactional(readOnly = true)
    public State findById(Long id) {
        return statePersistancePort.findById(id)
                .orElseThrow(StateNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<State> findAll() {
        return statePersistancePort.findAll();
    }

    @Override
    @Transactional
    public State save(State state) {
        return statePersistancePort.save(state);
    }

    @Override
    @Transactional
    public State update(Long id, State state) {
        return statePersistancePort.findById(id)
                .map(savedState -> {
                    savedState.setName(state.getName());
                    savedState.setIsActive(state.getIsActive());
                    return statePersistancePort.save(savedState);
                }).orElseThrow(StateNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (statePersistancePort.findById(id).isEmpty()) {
            throw new StateNotFoundException();
        }
        statePersistancePort.deleteById(id);
    }
}

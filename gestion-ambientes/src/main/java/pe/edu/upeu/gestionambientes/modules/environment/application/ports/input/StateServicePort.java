package pe.edu.upeu.gestionambientes.modules.environment.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;

import java.util.List;

public interface StateServicePort {
    State findById(Long id);
    List<State> findAll();
    State save(State state);
    State update(Long id,State state);
    void deleteById(Long id);
}

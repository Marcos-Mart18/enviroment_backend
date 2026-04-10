package pe.edu.upeu.gestionambientes.modules.environment.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;

import java.util.List;
import java.util.Optional;

public interface StatePersistancePort {
    Optional<State> findById(Long id);
    List<State> findAll();
    State save(State state);
    void deleteById(Long id);
}

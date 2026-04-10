package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.StateEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StatePersistenceMapper {
    StateEntity toStateEntity(State state);
    State toState(StateEntity entity);
    List<State> toStateList(List<StateEntity> entityList);
}

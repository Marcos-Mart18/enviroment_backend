package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.StateEntity;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StatePersistenceMapper {
    StateEntity toStateEntity(State state);
    State toState(StateEntity entity);
    List<State> toStateList(List<StateEntity> entities);
}

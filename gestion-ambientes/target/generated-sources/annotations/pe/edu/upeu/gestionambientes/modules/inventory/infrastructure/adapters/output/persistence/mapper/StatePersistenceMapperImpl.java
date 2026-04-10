package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.StateEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:44-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class StatePersistenceMapperImpl implements StatePersistenceMapper {

    @Override
    public StateEntity toStateEntity(State state) {
        if ( state == null ) {
            return null;
        }

        StateEntity.StateEntityBuilder stateEntity = StateEntity.builder();

        stateEntity.idState( state.getIdState() );
        stateEntity.name( state.getName() );
        stateEntity.isActive( state.getIsActive() );

        return stateEntity.build();
    }

    @Override
    public State toState(StateEntity entity) {
        if ( entity == null ) {
            return null;
        }

        State.StateBuilder state = State.builder();

        state.idState( entity.getIdState() );
        state.name( entity.getName() );
        state.isActive( entity.getIsActive() );

        return state.build();
    }

    @Override
    public List<State> toStateList(List<StateEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<State> list = new ArrayList<State>( entities.size() );
        for ( StateEntity stateEntity : entities ) {
            list.add( toState( stateEntity ) );
        }

        return list;
    }
}

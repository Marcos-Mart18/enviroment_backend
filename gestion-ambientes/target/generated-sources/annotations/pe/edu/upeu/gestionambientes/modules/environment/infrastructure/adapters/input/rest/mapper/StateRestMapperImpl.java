package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.StateCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.StateResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class StateRestMapperImpl implements StateRestMapper {

    @Override
    public State toState(StateCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        State.StateBuilder state = State.builder();

        state.name( request.getName() );
        state.isActive( request.getIsActive() );

        return state.build();
    }

    @Override
    public StateResponse toStateResponse(State state) {
        if ( state == null ) {
            return null;
        }

        StateResponse.StateResponseBuilder stateResponse = StateResponse.builder();

        if ( state.getIdState() != null ) {
            stateResponse.idState( state.getIdState() );
        }
        stateResponse.name( state.getName() );
        stateResponse.isActive( state.getIsActive() );

        return stateResponse.build();
    }

    @Override
    public List<StateResponse> toStateResponseList(List<State> states) {
        if ( states == null ) {
            return null;
        }

        List<StateResponse> list = new ArrayList<StateResponse>( states.size() );
        for ( State state : states ) {
            list.add( toStateResponse( state ) );
        }

        return list;
    }
}

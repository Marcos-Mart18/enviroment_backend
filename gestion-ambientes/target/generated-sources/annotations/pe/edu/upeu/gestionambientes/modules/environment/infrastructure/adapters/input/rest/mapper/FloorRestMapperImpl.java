package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.FloorCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.BuildingResponse;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.FloorResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class FloorRestMapperImpl implements FloorRestMapper {

    @Override
    public Floor toFloor(FloorCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Floor.FloorBuilder floor = Floor.builder();

        floor.building( mapIdBuilding( request.getIdBuilding() ) );
        floor.flatNumber( request.getFlatNumber() );
        floor.isActive( request.getIsActive() );

        return floor.build();
    }

    @Override
    public FloorResponse toFloorResponse(Floor Flat) {
        if ( Flat == null ) {
            return null;
        }

        FloorResponse.FloorResponseBuilder floorResponse = FloorResponse.builder();

        floorResponse.idFloor( Flat.getIdFloor() );
        floorResponse.isActive( Flat.getIsActive() );
        floorResponse.building( buildingToBuildingResponse( Flat.getBuilding() ) );

        return floorResponse.build();
    }

    @Override
    public List<FloorResponse> toFloorResponseList(List<Floor> Flats) {
        if ( Flats == null ) {
            return null;
        }

        List<FloorResponse> list = new ArrayList<FloorResponse>( Flats.size() );
        for ( Floor floor : Flats ) {
            list.add( toFloorResponse( floor ) );
        }

        return list;
    }

    protected BuildingResponse buildingToBuildingResponse(Building building) {
        if ( building == null ) {
            return null;
        }

        BuildingResponse.BuildingResponseBuilder buildingResponse = BuildingResponse.builder();

        buildingResponse.idBuilding( building.getIdBuilding() );
        buildingResponse.name( building.getName() );
        buildingResponse.isActive( building.getIsActive() );

        return buildingResponse.build();
    }
}

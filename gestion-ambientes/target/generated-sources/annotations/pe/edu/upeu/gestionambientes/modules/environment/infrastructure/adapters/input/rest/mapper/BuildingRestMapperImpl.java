package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.BuildingCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.BuildingResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:46-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class BuildingRestMapperImpl implements BuildingRestMapper {

    @Override
    public Building toBuilding(BuildingCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Building.BuildingBuilder building = Building.builder();

        building.name( request.getName() );
        building.isActive( request.getIsActive() );

        return building.build();
    }

    @Override
    public BuildingResponse toBuildingResponse(Building building) {
        if ( building == null ) {
            return null;
        }

        BuildingResponse.BuildingResponseBuilder buildingResponse = BuildingResponse.builder();

        buildingResponse.idBuilding( building.getIdBuilding() );
        buildingResponse.name( building.getName() );
        buildingResponse.isActive( building.getIsActive() );

        return buildingResponse.build();
    }

    @Override
    public List<BuildingResponse> toBuildingResponseList(List<Building> buildings) {
        if ( buildings == null ) {
            return null;
        }

        List<BuildingResponse> list = new ArrayList<BuildingResponse>( buildings.size() );
        for ( Building building : buildings ) {
            list.add( toBuildingResponse( building ) );
        }

        return list;
    }
}

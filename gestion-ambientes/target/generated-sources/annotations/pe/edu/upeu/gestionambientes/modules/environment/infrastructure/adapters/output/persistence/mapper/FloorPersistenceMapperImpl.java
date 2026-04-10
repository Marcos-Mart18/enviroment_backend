package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.FloorEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class FloorPersistenceMapperImpl implements FloorPersistenceMapper {

    @Override
    public FloorEntity toFloorEntity(Floor Flat) {
        if ( Flat == null ) {
            return null;
        }

        FloorEntity floorEntity = new FloorEntity();

        floorEntity.setBuildingEntity( mapBuildingToEntity( Flat.getBuilding() ) );
        floorEntity.setIdFloor( Flat.getIdFloor() );
        floorEntity.setFlatNumber( Flat.getFlatNumber() );
        floorEntity.setIsActive( Flat.getIsActive() );

        return floorEntity;
    }

    @Override
    public Floor toFloor(FloorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Floor.FloorBuilder floor = Floor.builder();

        floor.building( mapBuildingToDomain( entity.getBuildingEntity() ) );
        floor.idFloor( entity.getIdFloor() );
        floor.flatNumber( entity.getFlatNumber() );
        floor.isActive( entity.getIsActive() );

        return floor.build();
    }

    @Override
    public List<Floor> toFloorList(List<FloorEntity> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<Floor> list = new ArrayList<Floor>( entityList.size() );
        for ( FloorEntity floorEntity : entityList ) {
            list.add( toFloor( floorEntity ) );
        }

        return list;
    }
}

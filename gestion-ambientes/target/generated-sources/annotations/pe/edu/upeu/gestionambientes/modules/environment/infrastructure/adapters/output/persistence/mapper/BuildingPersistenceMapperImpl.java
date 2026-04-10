package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.BuildingEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:46-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class BuildingPersistenceMapperImpl implements BuildingPersistenceMapper {

    @Override
    public BuildingEntity toBuildingEntity(Building building) {
        if ( building == null ) {
            return null;
        }

        BuildingEntity.BuildingEntityBuilder buildingEntity = BuildingEntity.builder();

        buildingEntity.idBuilding( building.getIdBuilding() );
        buildingEntity.name( building.getName() );
        buildingEntity.isActive( building.getIsActive() );

        return buildingEntity.build();
    }

    @Override
    public Building toBuilding(BuildingEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Building.BuildingBuilder building = Building.builder();

        building.idBuilding( entity.getIdBuilding() );
        building.name( entity.getName() );
        building.isActive( entity.getIsActive() );

        return building.build();
    }

    @Override
    public List<Building> toBuildingList(List<BuildingEntity> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<Building> list = new ArrayList<Building>( entityList.size() );
        for ( BuildingEntity buildingEntity : entityList ) {
            list.add( toBuilding( buildingEntity ) );
        }

        return list;
    }
}

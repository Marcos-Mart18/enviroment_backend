package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.BuildingEntity;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.FloorEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FloorPersistenceMapper {
    @Mapping(target = "buildingEntity", source = "building", qualifiedByName = "mapBuildingToEntity")
    FloorEntity toFloorEntity(Floor Flat);
    @Mapping(target = "building", source = "buildingEntity", qualifiedByName = "mapBuildingToDomain")
    Floor toFloor(FloorEntity entity);
    List<Floor> toFloorList(List<FloorEntity> entityList);

    @Named("mapBuildingToEntity")
    default BuildingEntity mapBuildingToEntity(Building building) {
        if (building == null) return null;
        BuildingEntity entity = new BuildingEntity();
        entity.setIdBuilding(building.getIdBuilding());
        return entity;
    }

    @Named("mapBuildingToDomain")
    default Building mapBuildingToDomain(BuildingEntity entity) {
        if (entity == null) return null;
        Building domain = Building.builder()
            .idBuilding(entity.getIdBuilding())
            .name(entity.getName())
            .isActive(entity.getIsActive())
            .build();
        return domain;
    }
}
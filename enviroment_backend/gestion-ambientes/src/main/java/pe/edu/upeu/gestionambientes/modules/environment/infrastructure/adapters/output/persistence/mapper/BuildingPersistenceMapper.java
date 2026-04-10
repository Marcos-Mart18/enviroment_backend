package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.BuildingEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BuildingPersistenceMapper {

    BuildingEntity toBuildingEntity(Building building);
    Building toBuilding(BuildingEntity entity);
    List<Building> toBuildingList(List<BuildingEntity> entityList);
}

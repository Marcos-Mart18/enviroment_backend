package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.TypeAcademicSpaceEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TypeAcademicSpacePersistenceMapper {
    TypeAcademicSpaceEntity toTypeAcademicSpaceEntity(TypeAcademicSpace typeAcademicSpace);
    TypeAcademicSpace toTypeAcademicSpace(TypeAcademicSpaceEntity entity);
    List<TypeAcademicSpace> toTypeAcademicSpaceList(List<TypeAcademicSpaceEntity> entityList);
}

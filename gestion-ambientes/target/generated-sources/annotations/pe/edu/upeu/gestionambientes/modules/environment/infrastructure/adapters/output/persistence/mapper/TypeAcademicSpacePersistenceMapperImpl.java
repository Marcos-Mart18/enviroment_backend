package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.TypeAcademicSpaceEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:46-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class TypeAcademicSpacePersistenceMapperImpl implements TypeAcademicSpacePersistenceMapper {

    @Override
    public TypeAcademicSpaceEntity toTypeAcademicSpaceEntity(TypeAcademicSpace typeAcademicSpace) {
        if ( typeAcademicSpace == null ) {
            return null;
        }

        TypeAcademicSpaceEntity typeAcademicSpaceEntity = new TypeAcademicSpaceEntity();

        typeAcademicSpaceEntity.setIdTypeAcademicSpace( typeAcademicSpace.getIdTypeAcademicSpace() );
        typeAcademicSpaceEntity.setName( typeAcademicSpace.getName() );
        typeAcademicSpaceEntity.setIsActive( typeAcademicSpace.getIsActive() );

        return typeAcademicSpaceEntity;
    }

    @Override
    public TypeAcademicSpace toTypeAcademicSpace(TypeAcademicSpaceEntity entity) {
        if ( entity == null ) {
            return null;
        }

        TypeAcademicSpace.TypeAcademicSpaceBuilder typeAcademicSpace = TypeAcademicSpace.builder();

        typeAcademicSpace.idTypeAcademicSpace( entity.getIdTypeAcademicSpace() );
        typeAcademicSpace.name( entity.getName() );
        typeAcademicSpace.isActive( entity.getIsActive() );

        return typeAcademicSpace.build();
    }

    @Override
    public List<TypeAcademicSpace> toTypeAcademicSpaceList(List<TypeAcademicSpaceEntity> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeAcademicSpace> list = new ArrayList<TypeAcademicSpace>( entityList.size() );
        for ( TypeAcademicSpaceEntity typeAcademicSpaceEntity : entityList ) {
            list.add( toTypeAcademicSpace( typeAcademicSpaceEntity ) );
        }

        return list;
    }
}

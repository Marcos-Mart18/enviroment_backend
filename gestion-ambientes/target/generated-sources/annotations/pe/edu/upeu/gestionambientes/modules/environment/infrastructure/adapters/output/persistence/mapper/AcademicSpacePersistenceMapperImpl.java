package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.AcademicSpaceEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class AcademicSpacePersistenceMapperImpl implements AcademicSpacePersistenceMapper {

    @Override
    public AcademicSpaceEntity toAcademicSpaceEntity(AcademicSpace academicSpace) {
        if ( academicSpace == null ) {
            return null;
        }

        AcademicSpaceEntity academicSpaceEntity = new AcademicSpaceEntity();

        academicSpaceEntity.setTypeAcademicSpaceEntity( mapTypeAcademicSpaceEntity( academicSpace.getTypeAcademicSpace() ) );
        academicSpaceEntity.setStateEntity( mapStateToEntity( academicSpace.getState() ) );
        academicSpaceEntity.setFloorEntity( mapFloorToEntity( academicSpace.getFloor() ) );
        academicSpaceEntity.setIdAcademicSpace( academicSpace.getIdAcademicSpace() );
        academicSpaceEntity.setSpaceName( academicSpace.getSpaceName() );
        academicSpaceEntity.setObservation( academicSpace.getObservation() );
        academicSpaceEntity.setCapacity( academicSpace.getCapacity() );

        return academicSpaceEntity;
    }

    @Override
    public AcademicSpace toAcademicSpace(AcademicSpaceEntity entity) {
        if ( entity == null ) {
            return null;
        }

        AcademicSpace.AcademicSpaceBuilder academicSpace = AcademicSpace.builder();

        academicSpace.typeAcademicSpace( mapTypeAcademicSpaceToDomain( entity.getTypeAcademicSpaceEntity() ) );
        academicSpace.state( mapStateToDomain( entity.getStateEntity() ) );
        academicSpace.floor( mapFloorToDomain( entity.getFloorEntity() ) );
        academicSpace.idAcademicSpace( entity.getIdAcademicSpace() );
        academicSpace.spaceName( entity.getSpaceName() );
        academicSpace.observation( entity.getObservation() );
        academicSpace.capacity( entity.getCapacity() );

        return academicSpace.build();
    }

    @Override
    public List<AcademicSpace> toAcademicSpaceList(List<AcademicSpaceEntity> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<AcademicSpace> list = new ArrayList<AcademicSpace>( entityList.size() );
        for ( AcademicSpaceEntity academicSpaceEntity : entityList ) {
            list.add( toAcademicSpace( academicSpaceEntity ) );
        }

        return list;
    }
}

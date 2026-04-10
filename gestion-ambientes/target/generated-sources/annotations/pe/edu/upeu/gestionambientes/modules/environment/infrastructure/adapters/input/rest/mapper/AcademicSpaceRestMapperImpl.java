package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.AcademicSpaceCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.AcademicSpaceResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:46-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class AcademicSpaceRestMapperImpl implements AcademicSpaceRestMapper {

    @Override
    public AcademicSpace toAcademicSpace(AcademicSpaceCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        AcademicSpace.AcademicSpaceBuilder academicSpace = AcademicSpace.builder();

        academicSpace.state( mapIdState( request.getIdState() ) );
        academicSpace.floor( mapIdFloor( request.getIdFloor() ) );
        academicSpace.typeAcademicSpace( mapIdTypeAcademicSpace( request.getIdTypeAcademicSpace() ) );
        academicSpace.spaceName( request.getSpaceName() );
        academicSpace.observation( request.getObservation() );
        academicSpace.capacity( request.getCapacity() );

        return academicSpace.build();
    }

    @Override
    public AcademicSpaceResponse toAcademicSpaceResponse(AcademicSpace academicSpace) {
        if ( academicSpace == null ) {
            return null;
        }

        AcademicSpaceResponse.AcademicSpaceResponseBuilder academicSpaceResponse = AcademicSpaceResponse.builder();

        academicSpaceResponse.idFloor( mapFloorToResponse( academicSpace.getFloor() ) );
        academicSpaceResponse.idState( mapStateToResponse( academicSpace.getState() ) );
        academicSpaceResponse.idTypeAcademicSpace( mapTypeAcademicSpaceToResponse( academicSpace.getTypeAcademicSpace() ) );
        academicSpaceResponse.idAcademicSpace( academicSpace.getIdAcademicSpace() );
        academicSpaceResponse.spaceName( academicSpace.getSpaceName() );
        academicSpaceResponse.observation( academicSpace.getObservation() );
        academicSpaceResponse.capacity( academicSpace.getCapacity() );

        return academicSpaceResponse.build();
    }

    @Override
    public List<AcademicSpaceResponse> toAcademicSpaceResponseList(List<AcademicSpace> academicSpaces) {
        if ( academicSpaces == null ) {
            return null;
        }

        List<AcademicSpaceResponse> list = new ArrayList<AcademicSpaceResponse>( academicSpaces.size() );
        for ( AcademicSpace academicSpace : academicSpaces ) {
            list.add( toAcademicSpaceResponse( academicSpace ) );
        }

        return list;
    }
}

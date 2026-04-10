package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.TypeAcademicSpaceCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.TypeAcademicSpaceResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:45-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class TypeAcademicSpaceRestMapperImpl implements TypeAcademicSpaceRestMapper {

    @Override
    public TypeAcademicSpace toTypeAcademicSpace(TypeAcademicSpaceCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        TypeAcademicSpace.TypeAcademicSpaceBuilder typeAcademicSpace = TypeAcademicSpace.builder();

        typeAcademicSpace.name( request.getName() );
        typeAcademicSpace.isActive( request.getIsActive() );

        return typeAcademicSpace.build();
    }

    @Override
    public TypeAcademicSpaceResponse toTypeAcademicSpaceResponse(TypeAcademicSpace typeAcademicSpace) {
        if ( typeAcademicSpace == null ) {
            return null;
        }

        TypeAcademicSpaceResponse.TypeAcademicSpaceResponseBuilder typeAcademicSpaceResponse = TypeAcademicSpaceResponse.builder();

        typeAcademicSpaceResponse.idTypeAcademicSpace( typeAcademicSpace.getIdTypeAcademicSpace() );
        typeAcademicSpaceResponse.name( typeAcademicSpace.getName() );
        typeAcademicSpaceResponse.isActive( typeAcademicSpace.getIsActive() );

        return typeAcademicSpaceResponse.build();
    }

    @Override
    public List<TypeAcademicSpaceResponse> toTypeAcademicSpaceResponsesList(List<TypeAcademicSpace> typeAcademicSpaces) {
        if ( typeAcademicSpaces == null ) {
            return null;
        }

        List<TypeAcademicSpaceResponse> list = new ArrayList<TypeAcademicSpaceResponse>( typeAcademicSpaces.size() );
        for ( TypeAcademicSpace typeAcademicSpace : typeAcademicSpaces ) {
            list.add( toTypeAcademicSpaceResponse( typeAcademicSpace ) );
        }

        return list;
    }
}

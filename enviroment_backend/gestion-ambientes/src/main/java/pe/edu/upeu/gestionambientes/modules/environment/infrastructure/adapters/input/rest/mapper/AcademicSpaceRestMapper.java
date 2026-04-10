package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.State;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.request.AcademicSpaceCreateRequest;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.input.rest.model.response.AcademicSpaceResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AcademicSpaceRestMapper {
    @Mapping(target = "state", source = "idState", qualifiedByName = "mapIdState")
    @Mapping(target = "floor", source = "idFloor", qualifiedByName = "mapIdFloor")
    @Mapping(target = "typeAcademicSpace", source = "idTypeAcademicSpace", qualifiedByName = "mapIdTypeAcademicSpace")
    AcademicSpace toAcademicSpace(AcademicSpaceCreateRequest request);
    
    @Mapping(target = "idFloor", source = "floor", qualifiedByName = "mapFloorToResponse")
    @Mapping(target = "idState", source = "state", qualifiedByName = "mapStateToResponse")
    @Mapping(target = "idTypeAcademicSpace", source = "typeAcademicSpace", qualifiedByName = "mapTypeAcademicSpaceToResponse")
    AcademicSpaceResponse toAcademicSpaceResponse(AcademicSpace academicSpace);
    
    List<AcademicSpaceResponse> toAcademicSpaceResponseList(List<AcademicSpace> academicSpaces);

    @Named("mapIdState")
    default State mapIdState(Long idState) {
        if (idState == null) return null;
        return State.builder().idState(idState).build();
    }

    @Named("mapIdFloor")
    default Floor mapIdFloor(Long idFloor) {
        if (idFloor == null) return null;
        return Floor.builder().idFloor(idFloor).build();
    }

    @Named("mapIdTypeAcademicSpace")
    default TypeAcademicSpace mapIdTypeAcademicSpace(Long idTypeAcademicSpace) {
        if (idTypeAcademicSpace == null) return null;
        return TypeAcademicSpace.builder().idTypeAcademicSpace(idTypeAcademicSpace).build();
    }

    @Named("mapFloorToResponse")
    default Long mapFloorToResponse(Floor floor) {
        return floor != null ? floor.getIdFloor() : null;
    }

    @Named("mapStateToResponse")
    default Long mapStateToResponse(State state) {
        return state != null ? state.getIdState() : null;
    }

    @Named("mapTypeAcademicSpaceToResponse")
    default Long mapTypeAcademicSpaceToResponse(TypeAcademicSpace typeAcademicSpace) {
        return typeAcademicSpace != null ? typeAcademicSpace.getIdTypeAcademicSpace() : null;
    }
}
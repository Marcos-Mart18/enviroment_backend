package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.AcademicSpaceServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.port.output.AcademicSpaceLookupPort;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto.EnvAcademicSpaceDTO;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto.EnvBuildingDTO;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto.EnvFloorDTO;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto.EnvTypeAcademicSpaceDTO;

@Component
@Primary
@RequiredArgsConstructor
public class MonolithAcademicSpaceLookupAdapter implements AcademicSpaceLookupPort {

    private final AcademicSpaceServicePort academicSpaceServicePort;

    @Override
    public EnvAcademicSpaceDTO getById(Long id) {
        AcademicSpace academicSpace = academicSpaceServicePort.findById(id);
        return mapToDto(academicSpace);
    }

    private EnvAcademicSpaceDTO mapToDto(AcademicSpace academicSpace) {
        EnvAcademicSpaceDTO dto = new EnvAcademicSpaceDTO();
        dto.setIdAcademicSpace(academicSpace.getIdAcademicSpace());
        dto.setSpaceName(academicSpace.getSpaceName());
        dto.setCapacity(academicSpace.getCapacity());
        dto.setTypeAcademicSpace(mapTypeAcademicSpace(academicSpace.getTypeAcademicSpace()));
        dto.setFloor(mapFloor(academicSpace.getFloor()));
        return dto;
    }

    private EnvTypeAcademicSpaceDTO mapTypeAcademicSpace(TypeAcademicSpace typeAcademicSpace) {
        if (typeAcademicSpace == null) return null;
        EnvTypeAcademicSpaceDTO dto = new EnvTypeAcademicSpaceDTO();
        dto.setIdTypeAcademicSpace(typeAcademicSpace.getIdTypeAcademicSpace());
        dto.setName(typeAcademicSpace.getName());
        dto.setIsActive(typeAcademicSpace.getIsActive());
        return dto;
    }

    private EnvFloorDTO mapFloor(Floor floor) {
        if (floor == null) return null;
        EnvFloorDTO dto = new EnvFloorDTO();
        dto.setFloorNumber(floor.getFlatNumber());
        dto.setBuilding(mapBuilding(floor.getBuilding()));
        return dto;
    }

    private EnvBuildingDTO mapBuilding(Building building) {
        if (building == null) return null;
        EnvBuildingDTO dto = new EnvBuildingDTO();
        dto.setIdBuilding(building.getIdBuilding());
        dto.setName(building.getName());
        dto.setIsActive(building.getIsActive());
        return dto;
    }
}
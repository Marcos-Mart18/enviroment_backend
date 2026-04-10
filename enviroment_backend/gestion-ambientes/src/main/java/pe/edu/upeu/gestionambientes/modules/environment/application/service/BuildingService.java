package pe.edu.upeu.gestionambientes.modules.environment.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.BuildingServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.BuildingPersistancePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.exception.BuildingNotFoundException;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingService implements BuildingServicePort {

    private final BuildingPersistancePort buildingPersistancePort;

    @Override
    @Transactional(readOnly = true)
    public Building findById(Long id) {
        return buildingPersistancePort.findById(id)
                .orElseThrow(BuildingNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Building> findAll() {
        return buildingPersistancePort.findAll();
    }

    @Override
    @Transactional
    public Building save(Building building) {
        return buildingPersistancePort.save(building);
    }

    @Override
    @Transactional
    public Building update(Long id, Building building) {
        return buildingPersistancePort.findById(id)
                .map(saveBuilding -> {
                    saveBuilding.setName(building.getName());
                    saveBuilding.setIsActive(building.getIsActive());
                    return buildingPersistancePort.save(saveBuilding);
                }).orElseThrow(BuildingNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (buildingPersistancePort.findById(id).isEmpty()) {
            throw new BuildingNotFoundException();
        }
        buildingPersistancePort.deleteById(id);
    }
}

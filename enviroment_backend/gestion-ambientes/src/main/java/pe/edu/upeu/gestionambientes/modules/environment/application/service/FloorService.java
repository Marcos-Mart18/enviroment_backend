package pe.edu.upeu.gestionambientes.modules.environment.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.FloorServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.FloorPersistancePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.exception.FloorNotFoundException;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;

import java.util.List;
@Service
@RequiredArgsConstructor
public class FloorService implements FloorServicePort {

    private final FloorPersistancePort floorPersistancePort;

    @Override
    @Transactional(readOnly = true)
    public Floor findById(Long id) {
        return floorPersistancePort.findById(id)
                .orElseThrow(FloorNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Floor> findAll() {
        return floorPersistancePort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Floor> findByBuildingId(Long buildingId) {
        return floorPersistancePort.findByBuildingId(buildingId);
    }

    @Override
    @Transactional
    public Floor save(Floor floor) {
        return floorPersistancePort.save(floor);
    }

    @Override
    @Transactional
    public Floor update(Long id, Floor floor) {
        return floorPersistancePort.findById(id)
                .map(savedFloor -> {
                    savedFloor.setFlatNumber(floor.getFlatNumber());
                    savedFloor.setIsActive(floor.getIsActive());
                    savedFloor.setBuilding(floor.getBuilding());
                    return floorPersistancePort.save(savedFloor);
                }).orElseThrow(FloorNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (floorPersistancePort.findById(id).isEmpty()) {
            throw new FloorNotFoundException();
        }
        floorPersistancePort.deleteById(id);
    }
}
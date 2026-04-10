package pe.edu.upeu.gestionambientes.modules.environment.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Floor;

import java.util.List;
import java.util.Optional;

public interface FloorPersistancePort {
    Optional<Floor> findById(Long id);
    List<Floor> findAll();
    List<Floor> findByBuildingId(Long buildingId);
    Floor save(Floor Flat);
    void deleteById(Long id);
}
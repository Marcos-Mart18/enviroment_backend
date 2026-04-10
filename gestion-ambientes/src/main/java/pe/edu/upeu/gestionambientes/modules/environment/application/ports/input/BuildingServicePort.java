package pe.edu.upeu.gestionambientes.modules.environment.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.Building;

import java.util.List;

public interface BuildingServicePort {
    Building findById(Long id);
    List<Building> findAll();
    Building save(Building building);
    Building update(Long id,Building building);
    void deleteById(Long id);
}

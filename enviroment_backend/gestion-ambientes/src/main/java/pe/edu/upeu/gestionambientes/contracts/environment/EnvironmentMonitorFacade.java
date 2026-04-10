package pe.edu.upeu.gestionambientes.contracts.environment;

import pe.edu.upeu.gestionambientes.contracts.dto.EnvironmentStatus;

import java.util.Optional;

/**
 * Exposes environment readings such as classroom capacity and lab sensors.
 * Implementations will eventually wrap existing services from the
 * {@code microservice-enviroment} module.
 */
public interface EnvironmentMonitorFacade {

    Optional<EnvironmentStatus> findByClassroom(String classroomCode);
}

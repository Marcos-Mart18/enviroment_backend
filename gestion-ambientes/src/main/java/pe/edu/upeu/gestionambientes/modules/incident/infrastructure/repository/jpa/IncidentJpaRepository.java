package pe.edu.upeu.gestionambientes.modules.incident.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.incident.domain.model.Incident;

public interface IncidentJpaRepository extends JpaRepository<Incident, Long> {

    @EntityGraph(attributePaths = {"severity", "status"})
    @Override
    java.util.Optional<Incident> findById(Long id);

    @EntityGraph(attributePaths = {"severity", "status"})
    @Override
    java.util.List<Incident> findAll();
}

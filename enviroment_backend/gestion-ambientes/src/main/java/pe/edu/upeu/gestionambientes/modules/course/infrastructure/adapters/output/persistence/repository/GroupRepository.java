package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.GroupEntity;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends JpaRepository<GroupEntity, Long> {

    // Removed @EntityGraph(attributePaths = {"cycle"}) - no cycle in new schema
}

package pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.environment.infrastructure.adapters.output.persistence.entity.AcademicSpaceEntity;

public interface AcademicSpaceRepository extends JpaRepository<AcademicSpaceEntity, Long> {

    @EntityGraph(attributePaths = {"floorEntity", "floorEntity.buildingEntity", "stateEntity", "typeAcademicSpaceEntity"})
    @Override
    java.util.Optional<AcademicSpaceEntity> findById(Long id);

    @EntityGraph(attributePaths = {"floorEntity", "floorEntity.buildingEntity", "stateEntity", "typeAcademicSpaceEntity"})
    @Override
    java.util.List<AcademicSpaceEntity> findAll();
}

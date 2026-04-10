package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.ResourceAssignmentEntity;

import java.util.List;

public interface ResourceAssignmentRepository extends JpaRepository<ResourceAssignmentEntity, Long> {
    
    @EntityGraph(attributePaths = {"resource"})
    @Override
    java.util.Optional<ResourceAssignmentEntity> findById(Long id);

    @EntityGraph(attributePaths = {"resource"})
    @Override
    java.util.List<ResourceAssignmentEntity> findAll();

    @EntityGraph(attributePaths = {"resource"})
    List<ResourceAssignmentEntity> findByIdResource(Long idResource);

    @EntityGraph(attributePaths = {"resource"})
    List<ResourceAssignmentEntity> findByIdAcademicSpace(Long idAcademicSpace);
}

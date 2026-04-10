package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseAssignmentEntity;

import java.util.List;
import java.util.Optional;

public interface CourseAssignmentRepository extends JpaRepository<CourseAssignmentEntity, Long> {

    @Override
    @EntityGraph(attributePaths = {"teacher"})
    Optional<CourseAssignmentEntity> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"teacher"})
    List<CourseAssignmentEntity> findAll();

    // Required custom query to ensure entity is recognized
    boolean existsByIdAssignment(Long id);
}

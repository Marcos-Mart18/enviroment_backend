package pe.edu.upeu.gestionambientes.modules.course.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;

import java.util.List;
import java.util.Optional;

public interface CourseAssignmentPersistencePort {

    Optional<CourseAssignment> findById(Long id);

    List<CourseAssignment> findAll();

    CourseAssignment save(CourseAssignment courseAssignment);

    void deleteById(Long id);
}

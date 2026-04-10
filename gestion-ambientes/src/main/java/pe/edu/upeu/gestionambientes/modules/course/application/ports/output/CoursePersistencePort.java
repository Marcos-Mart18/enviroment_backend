package pe.edu.upeu.gestionambientes.modules.course.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CoursePersistencePort {
    Optional<Course> findById(Long id);
    List<Course> findAll();
    Course save(Course course);
    void deleteById(Long id);
    Optional<Course> findByCode(String code);
}

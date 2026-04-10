package pe.edu.upeu.gestionambientes.modules.course.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseServicePort {
    Course findById(Long id);
    List<Course> findAll();
    Course save(Course course);
    Course update(Long id, Course course);
    void deleteById(Long id);
    Optional<Course> findByCode(String code);
}

package pe.edu.upeu.gestionambientes.modules.course.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherPersistencePort {
    Optional<Teacher> findById(Long id);
    List<Teacher> findAll();
    Teacher save(Teacher teacher);
    void deleteById(Long id);
}

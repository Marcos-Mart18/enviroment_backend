package pe.edu.upeu.gestionambientes.modules.course.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;

import java.util.List;

public interface TeacherServicePort {
    Teacher findById(Long id);
    List<Teacher> findAll();
    Teacher save(Teacher teacher);
    Teacher update(Long id, Teacher teacher);
    void deleteById(Long id);
}

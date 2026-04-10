package pe.edu.upeu.gestionambientes.modules.course.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;

import java.util.List;

public interface CourseAssignmentServicePort {

    CourseAssignment findById(Long id);

    List<CourseAssignment> findAll();

    CourseAssignment save(CourseAssignment courseAssignment);

    void deleteById(Long id);
}
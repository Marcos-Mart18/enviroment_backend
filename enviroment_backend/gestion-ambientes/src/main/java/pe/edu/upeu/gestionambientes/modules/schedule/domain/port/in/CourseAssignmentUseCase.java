package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;

import java.util.List;

public interface CourseAssignmentUseCase {
    CourseAssignment create(CourseAssignment courseAssignment);
    CourseAssignment update(Long id, CourseAssignment courseAssignment);
    void delete(Long id);
    CourseAssignment findById(Long id);
    List<CourseAssignment> findAll();
    List<CourseAssignment> findPending();
}
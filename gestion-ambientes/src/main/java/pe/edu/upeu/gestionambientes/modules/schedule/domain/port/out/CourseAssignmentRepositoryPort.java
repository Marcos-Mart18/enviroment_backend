package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;

import java.util.List;

public interface CourseAssignmentRepositoryPort {
    CourseAssignment save(CourseAssignment courseAssignment);
    List<CourseAssignment> findAll();
    CourseAssignment findById(Long id);
    List<CourseAssignment> findByIsAssignedFalse();
    void deleteById(Long id);
}
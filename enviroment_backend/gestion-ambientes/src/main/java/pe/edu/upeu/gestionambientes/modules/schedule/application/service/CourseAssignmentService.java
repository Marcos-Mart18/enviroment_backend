package pe.edu.upeu.gestionambientes.modules.schedule.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.CourseAssignmentUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.CourseAssignmentRepositoryPort;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseAssignmentService implements CourseAssignmentUseCase {

    private final CourseAssignmentRepositoryPort repositoryPort;

    @Override
    public CourseAssignment create(CourseAssignment courseAssignment) {
        // Set default values
        if (courseAssignment.getAssignedHours() == null) {
            courseAssignment.setAssignedHours(0);
        }
        return repositoryPort.save(courseAssignment);
    }

    @Override
    public CourseAssignment update(Long id, CourseAssignment courseAssignment) {
        CourseAssignment existing = repositoryPort.findById(id);
        if (existing == null) {
            throw new RuntimeException("CourseAssignment not found with id: " + id);
        }
        courseAssignment.setIdCourseAssignment(id);
        // Set default values
        if (courseAssignment.getAssignedHours() == null) {
            courseAssignment.setAssignedHours(0);
        }
        return repositoryPort.save(courseAssignment);
    }

    @Override
    public void delete(Long id) {
        repositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseAssignment findById(Long id) {
        return repositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseAssignment> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseAssignment> findPending() {
        return repositoryPort.findByIsAssignedFalse();
    }
}
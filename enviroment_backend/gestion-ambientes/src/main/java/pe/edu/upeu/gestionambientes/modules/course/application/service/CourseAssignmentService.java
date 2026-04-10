package pe.edu.upeu.gestionambientes.modules.course.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.CourseAssignmentServicePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.CourseAssignmentPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.TeacherPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.CourseAssignmentNotFoundException;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.TeacherNotFoundException;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;

import java.util.List;

@Service
public class CourseAssignmentService implements CourseAssignmentServicePort {

    private final CourseAssignmentPersistencePort persistencePort;
    private final TeacherPersistencePort teacherPersistencePort;

    public CourseAssignmentService(CourseAssignmentPersistencePort persistencePort,
                                   TeacherPersistencePort teacherPersistencePort) {
        this.persistencePort = persistencePort;
        this.teacherPersistencePort = teacherPersistencePort;
    }

    @Override
    @Transactional(readOnly = true)
    public CourseAssignment findById(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(CourseAssignmentNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseAssignment> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional
    public CourseAssignment save(CourseAssignment courseAssignment) {
        validate(courseAssignment);
        return persistencePort.save(courseAssignment);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        persistencePort.deleteById(id);
    }

    private void validate(CourseAssignment courseAssignment) {
        if (courseAssignment.getIdTeacher() == null) {
            throw new IllegalArgumentException("La asignación de curso debe referenciar un docente.");
        }

        teacherPersistencePort.findById(courseAssignment.getIdTeacher())
                .orElseThrow(TeacherNotFoundException::new);
    }
}
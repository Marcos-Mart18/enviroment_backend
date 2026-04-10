package pe.edu.upeu.gestionambientes.modules.course.application.service;

import org.springframework.stereotype.Service;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.CourseServicePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.CoursePersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.CourseNotFoundException;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.shared.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements CourseServicePort {

    private final CoursePersistencePort persistencePort;

    public CourseService(CoursePersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    public Course findById(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(CourseNotFoundException::new);
    }

    @Override
    public List<Course> findAll() {
        return persistencePort.findAll();
    }

    @Override
    public Course save(Course course) {
        normalize(course);
        return persistencePort.save(course);
    }

    @Override
    public Course update(Long id, Course course) {
        return persistencePort.findById(id)
                .map(savedCourse -> {
                    normalize(course);
                    savedCourse.setCode(course.getCode());
                    savedCourse.setName(course.getName());
                    savedCourse.setTotalHours(course.getTotalHours());
                    return persistencePort.save(savedCourse);
                })
                .orElseThrow(CourseNotFoundException::new);
    }

    @Override
    public void deleteById(Long id) {
        if (persistencePort.findById(id).isEmpty()) {
            throw new CourseNotFoundException();
        }
        persistencePort.deleteById(id);
    }

    @Override
    public Optional<Course> findByCode(String code) {
        return persistencePort.findByCode(code);
    }

    private void normalize(Course course) {
        course.setCode(StringUtils.normalize(course.getCode()));
        course.setName(StringUtils.normalize(course.getName()));
    }
}

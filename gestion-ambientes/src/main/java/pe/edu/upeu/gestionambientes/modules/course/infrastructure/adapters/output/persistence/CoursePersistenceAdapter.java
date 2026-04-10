package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.CoursePersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper.CoursePersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Component
public class CoursePersistenceAdapter implements CoursePersistencePort {

    private final CourseRepository repository;
    private final CoursePersistenceMapper mapper;

    public CoursePersistenceAdapter(CourseRepository repository, CoursePersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Course> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return mapper.toDomainList(repository.findAll());
    }

    @Override
    public Course save(Course course) {
        // JPA detecta si es INSERT (id=null) o UPDATE (id!=null)
        return mapper.toDomain(repository.save(mapper.toEntity(course)));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Course> findByCode(String code) {
        return repository.findByCode(code).map(mapper::toDomain);
    }
}

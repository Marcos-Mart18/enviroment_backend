package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.CourseAssignmentPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper.CourseAssignmentPersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository.CourseAssignmentRepository;

import java.util.List;
import java.util.Optional;

@Component
public class CourseAssignmentPersistenceAdapter implements CourseAssignmentPersistencePort {

    private final CourseAssignmentRepository repository;
    private final CourseAssignmentPersistenceMapper mapper;

    public CourseAssignmentPersistenceAdapter(CourseAssignmentRepository repository,
                                              CourseAssignmentPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<CourseAssignment> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<CourseAssignment> findAll() {
        return mapper.toDomainList(repository.findAll());
    }

    @Override
    public CourseAssignment save(CourseAssignment courseAssignment) {
        return mapper.toDomain(repository.save(mapper.toEntity(courseAssignment)));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

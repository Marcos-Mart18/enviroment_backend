package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.TeacherPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper.TeacherPersistenceMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository.TeacherRepository;

import java.util.List;
import java.util.Optional;

@Component
public class TeacherPersistenceAdapter implements TeacherPersistencePort {

    private final TeacherRepository repository;
    private final TeacherPersistenceMapper mapper;

    public TeacherPersistenceAdapter(TeacherRepository repository, TeacherPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Teacher> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Teacher> findAll() {
        return mapper.toDomainList(repository.findAll());
    }

    @Override
    public Teacher save(Teacher teacher) {
        // JPA detecta si es INSERT (id=null) o UPDATE (id!=null)
        return mapper.toDomain(repository.save(mapper.toEntity(teacher)));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

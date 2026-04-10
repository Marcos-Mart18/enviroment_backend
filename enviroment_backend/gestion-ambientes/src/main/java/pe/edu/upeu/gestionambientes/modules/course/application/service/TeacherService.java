package pe.edu.upeu.gestionambientes.modules.course.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.TeacherServicePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.TeacherPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.TeacherNotFoundException;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.shared.util.StringUtils;

import java.util.List;

@Service
public class TeacherService implements TeacherServicePort {

    private final TeacherPersistencePort persistencePort;

    public TeacherService(TeacherPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    @Transactional(readOnly = true)
    public Teacher findById(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(TeacherNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Teacher> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional
    public Teacher save(Teacher teacher) {
        normalize(teacher);
        return persistencePort.save(teacher);
    }

    @Override
    @Transactional
    public Teacher update(Long id, Teacher teacher) {
        return persistencePort.findById(id)
                .map(savedTeacher -> {
                    normalize(teacher);
                    savedTeacher.setName(teacher.getName());
                    savedTeacher.setLastName(teacher.getLastName());
                    savedTeacher.setEmail(teacher.getEmail());
                    return persistencePort.save(savedTeacher);
                })
                .orElseThrow(TeacherNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (persistencePort.findById(id).isEmpty()) {
            throw new TeacherNotFoundException();
        }
        persistencePort.deleteById(id);
    }

    private void normalize(Teacher teacher) {
        teacher.setName(StringUtils.normalize(teacher.getName()));
        teacher.setLastName(StringUtils.normalize(teacher.getLastName()));
        teacher.setEmail(StringUtils.normalize(teacher.getEmail()));
    }
}

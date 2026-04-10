package pe.edu.upeu.gestionambientes.modules.schedule.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.TeacherAvailabilityUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.TeacherAvailabilityRepositoryPort;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherAvailabilityService implements TeacherAvailabilityUseCase {

    private final TeacherAvailabilityRepositoryPort repositoryPort;

    @Override
    public TeacherAvailability create(TeacherAvailability teacherAvailability) {
        return repositoryPort.save(teacherAvailability);
    }

    @Override
    public TeacherAvailability update(Long id, TeacherAvailability teacherAvailability) {
        TeacherAvailability existing = repositoryPort.findById(id);
        if (existing == null) {
            throw new RuntimeException("TeacherAvailability not found with id: " + id);
        }
        teacherAvailability.setIdAvailability(id);
        return repositoryPort.save(teacherAvailability);
    }

    @Override
    public void delete(Long id) {
        repositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherAvailability findById(Long id) {
        return repositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherAvailability> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherAvailability> findByTeacherId(Long teacherId) {
        return repositoryPort.findByTeacherId(teacherId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherAvailability> findByTeacherIdAndWeekDay(Long teacherId, Long weekDayId) {
        return repositoryPort.findByTeacherIdAndWeekDay(teacherId, weekDayId);
    }
}
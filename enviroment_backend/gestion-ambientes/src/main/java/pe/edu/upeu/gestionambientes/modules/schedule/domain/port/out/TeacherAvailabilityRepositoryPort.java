package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;

import java.util.List;

public interface TeacherAvailabilityRepositoryPort {
    TeacherAvailability save(TeacherAvailability teacherAvailability);
    List<TeacherAvailability> findAll();
    TeacherAvailability findById(Long id);
    List<TeacherAvailability> findByTeacherId(Long teacherId);
    List<TeacherAvailability> findByTeacherIdAndWeekDay(Long teacherId, Long weekDayId);
    void deleteById(Long id);
}
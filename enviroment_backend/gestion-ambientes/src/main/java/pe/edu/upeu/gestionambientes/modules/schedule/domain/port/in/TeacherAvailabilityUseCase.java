package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;

import java.util.List;

public interface TeacherAvailabilityUseCase {
    TeacherAvailability create(TeacherAvailability teacherAvailability);
    TeacherAvailability update(Long id, TeacherAvailability teacherAvailability);
    void delete(Long id);
    TeacherAvailability findById(Long id);
    List<TeacherAvailability> findAll();
    List<TeacherAvailability> findByTeacherId(Long teacherId);
    List<TeacherAvailability> findByTeacherIdAndWeekDay(Long teacherId, Long weekDayId);
}
package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;

import java.util.List;

public interface FacultyWorkDayRepositoryPort {
    FacultyWorkDay save(FacultyWorkDay facultyWorkDay);
    List<FacultyWorkDay> findAll();
    FacultyWorkDay findById(Long id);
    List<FacultyWorkDay> findByIdProfessionalSchool(Integer professionalSchoolId);
    void deleteById(Long id);
}
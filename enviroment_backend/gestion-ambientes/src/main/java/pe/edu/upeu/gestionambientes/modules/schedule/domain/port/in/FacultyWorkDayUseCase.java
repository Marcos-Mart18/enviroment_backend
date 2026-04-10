package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;

import java.util.List;

public interface FacultyWorkDayUseCase {
    FacultyWorkDay create(FacultyWorkDay facultyWorkDay);
    FacultyWorkDay update(Long id, FacultyWorkDay facultyWorkDay);
    void delete(Long id);
    FacultyWorkDay findById(Long id);
    List<FacultyWorkDay> findAll();
    List<FacultyWorkDay> findByProfessionalSchool(Integer professionalSchoolId);
}
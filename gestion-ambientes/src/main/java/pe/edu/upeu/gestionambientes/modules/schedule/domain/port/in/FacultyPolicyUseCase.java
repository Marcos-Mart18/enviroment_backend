package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;

import java.util.List;

public interface FacultyPolicyUseCase {
    FacultyPolicy create(FacultyPolicy facultyPolicy);
    FacultyPolicy update(Long id, FacultyPolicy facultyPolicy);
    void delete(Long id);
    FacultyPolicy findById(Long id);
    List<FacultyPolicy> findAll();
    FacultyPolicy findActive();
}
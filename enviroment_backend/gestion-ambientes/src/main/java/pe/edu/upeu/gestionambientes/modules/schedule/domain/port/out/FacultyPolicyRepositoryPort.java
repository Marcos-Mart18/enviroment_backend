package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;

import java.util.List;

public interface FacultyPolicyRepositoryPort {
    FacultyPolicy save(FacultyPolicy facultyPolicy);
    List<FacultyPolicy> findAll();
    FacultyPolicy findById(Long id);
    void deleteById(Long id);
}
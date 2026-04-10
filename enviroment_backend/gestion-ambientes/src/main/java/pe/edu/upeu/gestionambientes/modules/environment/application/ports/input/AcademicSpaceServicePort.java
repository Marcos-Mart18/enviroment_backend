package pe.edu.upeu.gestionambientes.modules.environment.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;

import java.util.List;

public interface AcademicSpaceServicePort {
    AcademicSpace findById(Long id);
    List<AcademicSpace> findAll();
    AcademicSpace save(AcademicSpace academicSpace);
    AcademicSpace update(Long id,AcademicSpace academicSpace);
    void deleteById(Long id);
}

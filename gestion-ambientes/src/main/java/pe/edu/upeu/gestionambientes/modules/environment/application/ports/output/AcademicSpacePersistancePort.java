package pe.edu.upeu.gestionambientes.modules.environment.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;

import java.util.List;
import java.util.Optional;

public interface AcademicSpacePersistancePort {
    Optional<AcademicSpace> findById(Long id);
    List<AcademicSpace> findAll();
    AcademicSpace save(AcademicSpace academicSpace);
    void deleteById(Long id);
}

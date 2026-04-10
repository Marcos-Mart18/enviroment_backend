package pe.edu.upeu.gestionambientes.modules.environment.application.ports.output;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;

import java.util.List;
import java.util.Optional;

public interface TypeAcademicSpacePersistancePort {
    Optional<TypeAcademicSpace> findById(Long id);
    List<TypeAcademicSpace> findAll();
    TypeAcademicSpace save(TypeAcademicSpace typeAcademicSpace);
    void deleteById(Long id);
}

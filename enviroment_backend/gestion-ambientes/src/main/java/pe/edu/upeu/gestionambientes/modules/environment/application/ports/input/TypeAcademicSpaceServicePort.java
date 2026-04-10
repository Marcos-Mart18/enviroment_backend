package pe.edu.upeu.gestionambientes.modules.environment.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;

import java.util.List;

public interface TypeAcademicSpaceServicePort {
    TypeAcademicSpace findById(Long id);
    List<TypeAcademicSpace> findAll();
    TypeAcademicSpace save(TypeAcademicSpace typeAcademicSpace);
    TypeAcademicSpace update(Long id,TypeAcademicSpace typeAcademicSpace);
    void deleteById(Long id);
}

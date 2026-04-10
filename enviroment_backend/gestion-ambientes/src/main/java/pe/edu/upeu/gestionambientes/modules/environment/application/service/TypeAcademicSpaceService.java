package pe.edu.upeu.gestionambientes.modules.environment.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.TypeAcademicSpaceServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.TypeAcademicSpacePersistancePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.exception.TypeAcademicSpaceNotFoundException;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.TypeAcademicSpace;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TypeAcademicSpaceService implements TypeAcademicSpaceServicePort {
    private final TypeAcademicSpacePersistancePort typeAcademicSpacePersistancePort;

    @Override
    @Transactional(readOnly = true)
    public TypeAcademicSpace findById(Long id) {
        return typeAcademicSpacePersistancePort.findById(id)
                .orElseThrow(TypeAcademicSpaceNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TypeAcademicSpace> findAll() {
        return typeAcademicSpacePersistancePort.findAll();
    }

    @Override
    @Transactional
    public TypeAcademicSpace save(TypeAcademicSpace typeAcademicSpace) {
        return typeAcademicSpacePersistancePort.save(typeAcademicSpace);
    }

    @Override
    @Transactional
    public TypeAcademicSpace update(Long id, TypeAcademicSpace typeAcademicSpace) {
        return typeAcademicSpacePersistancePort.findById(id)
                .map(savedTypeAcademicSpace -> {
                    savedTypeAcademicSpace.setName(typeAcademicSpace.getName());
                    savedTypeAcademicSpace.setIsActive(typeAcademicSpace.getIsActive());
                    return typeAcademicSpacePersistancePort.save(savedTypeAcademicSpace);
                }).orElseThrow(TypeAcademicSpaceNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (typeAcademicSpacePersistancePort.findById(id).isEmpty()) {
            throw new TypeAcademicSpaceNotFoundException();
        }
        typeAcademicSpacePersistancePort.deleteById(id);
    }
}

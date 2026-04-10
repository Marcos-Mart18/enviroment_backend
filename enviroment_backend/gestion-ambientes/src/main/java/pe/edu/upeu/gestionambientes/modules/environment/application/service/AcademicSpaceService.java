package pe.edu.upeu.gestionambientes.modules.environment.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.input.AcademicSpaceServicePort;
import pe.edu.upeu.gestionambientes.modules.environment.application.ports.output.AcademicSpacePersistancePort;
import pe.edu.upeu.gestionambientes.modules.environment.domain.exception.AcademicSpaceNotFoundException;
import pe.edu.upeu.gestionambientes.modules.environment.domain.model.AcademicSpace;

import java.util.List;
@Service
@RequiredArgsConstructor
public class AcademicSpaceService implements AcademicSpaceServicePort {

    private final AcademicSpacePersistancePort academicSpacePersistancePort;

    @Override
    @Transactional(readOnly = true)
    public AcademicSpace findById(Long id) {
        return academicSpacePersistancePort.findById(id)
                .orElseThrow(AcademicSpaceNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicSpace> findAll() {
        return academicSpacePersistancePort.findAll();
    }

    @Override
    @Transactional
    public AcademicSpace save(AcademicSpace academicSpace) {
        return academicSpacePersistancePort.save(academicSpace);
    }

    @Override
    @Transactional
    public AcademicSpace update(Long id, AcademicSpace academicSpace) {
        return academicSpacePersistancePort.findById(id)
                .map(savedAcademicSpace -> {
                    savedAcademicSpace.setSpaceName(academicSpace.getSpaceName());
                    savedAcademicSpace.setObservation(academicSpace.getObservation());
                    savedAcademicSpace.setCapacity(academicSpace.getCapacity());
                    savedAcademicSpace.setState(academicSpace.getState());
                    savedAcademicSpace.setFloor(academicSpace.getFloor());
                    savedAcademicSpace.setTypeAcademicSpace(academicSpace.getTypeAcademicSpace());
                    return academicSpacePersistancePort.save(savedAcademicSpace);
                }).orElseThrow(AcademicSpaceNotFoundException::new);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (academicSpacePersistancePort.findById(id).isEmpty()) {
            throw new AcademicSpaceNotFoundException();
        }
        academicSpacePersistancePort.deleteById(id);
    }
}
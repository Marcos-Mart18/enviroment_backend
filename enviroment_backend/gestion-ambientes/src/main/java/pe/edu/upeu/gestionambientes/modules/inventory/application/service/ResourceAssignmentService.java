package pe.edu.upeu.gestionambientes.modules.inventory.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.input.ResourceAssignmentServicePort;
import pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output.ResourceAssignmentPersistencePort;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.exception.ResourceAssignmentNotFoundException;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.ResourceAssignment;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.EnvironmentClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceAssignmentService implements ResourceAssignmentServicePort {

    private final ResourceAssignmentPersistencePort persistencePort;
    private final EnvironmentClient environmentClient;

    @Override
    @Transactional(readOnly = true)
    public ResourceAssignment findById(Long id) {
        return persistencePort.findById(id).orElseThrow(() -> new ResourceAssignmentNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findAll() {
        return persistencePort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findByResourceId(Long resourceId) {
        return persistencePort.findByResourceId(resourceId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceAssignment> findByAcademicSpaceId(Long academicSpaceId) {
        return persistencePort.findByAcademicSpaceId(academicSpaceId);
    }

    @Override
    @Transactional
    public ResourceAssignment save(ResourceAssignment resourceAssignment) {
        validateAcademicSpace(resourceAssignment.getIdAcademicSpace());
        return persistencePort.save(resourceAssignment);
    }

    @Override
    @Transactional
    public ResourceAssignment update(Long id, ResourceAssignment resourceAssignment) {
        ResourceAssignment existing = findById(id);
        validateAcademicSpace(resourceAssignment.getIdAcademicSpace());
        existing.setIdAcademicSpace(resourceAssignment.getIdAcademicSpace());
        existing.setIdResource(resourceAssignment.getIdResource());
        return persistencePort.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        persistencePort.deleteById(id);
    }

    private void validateAcademicSpace(Long idAcademicSpace) {
        if (idAcademicSpace == null || !environmentClient.existsAcademicSpace(idAcademicSpace)) {
            throw new IllegalArgumentException("Invalid academic_space id: " + idAcademicSpace);
        }
    }
}

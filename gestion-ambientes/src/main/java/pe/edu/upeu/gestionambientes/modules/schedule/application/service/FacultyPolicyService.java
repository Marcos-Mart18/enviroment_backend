package pe.edu.upeu.gestionambientes.modules.schedule.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.FacultyPolicyUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.FacultyPolicyRepositoryPort;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class FacultyPolicyService implements FacultyPolicyUseCase {

    private final FacultyPolicyRepositoryPort repositoryPort;

    @Override
    public FacultyPolicy create(FacultyPolicy facultyPolicy) {
        return repositoryPort.save(facultyPolicy);
    }

    @Override
    public FacultyPolicy update(Long id, FacultyPolicy facultyPolicy) {
        Optional<FacultyPolicy> existing = Optional.ofNullable(repositoryPort.findById(id));
        if (existing.isEmpty()) {
            throw new RuntimeException("FacultyPolicy not found with id: " + id);
        }
        facultyPolicy.setIdFacultyPolicy(id);
        return repositoryPort.save(facultyPolicy);
    }

    @Override
    public void delete(Long id) {
        repositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyPolicy findById(Long id) {
        return repositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyPolicy> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyPolicy findActive() {
        return repositoryPort.findAll().stream()
                .filter(p -> Boolean.TRUE.equals(p.getIsActive()))
                .findFirst()
                .orElse(null);
    }
}
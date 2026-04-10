package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.FacultyPolicyRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyPolicyEntity;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyPolicyMapper;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.FacultyPolicyJpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class FacultyPolicyRepositoryAdapter implements FacultyPolicyRepositoryPort {
    
    private final FacultyPolicyJpaRepository jpaRepository;
    
    @Override
    public FacultyPolicy save(FacultyPolicy facultyPolicy) {
        FacultyPolicyEntity entity = FacultyPolicyMapper.toEntity(facultyPolicy);
        entity = jpaRepository.save(entity);
        return FacultyPolicyMapper.toDomain(entity);
    }
    
    @Override
    public List<FacultyPolicy> findAll() {
        return jpaRepository.findAll().stream()
                .map(FacultyPolicyMapper::toDomain)
                .toList();
    }
    
    @Override
    public FacultyPolicy findById(Long id) {
        Optional<FacultyPolicyEntity> entity = jpaRepository.findById(id);
        return entity.map(FacultyPolicyMapper::toDomain).orElse(null);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
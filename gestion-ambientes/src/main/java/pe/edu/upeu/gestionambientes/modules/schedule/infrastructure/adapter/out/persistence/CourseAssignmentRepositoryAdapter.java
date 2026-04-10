package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.CourseAssignmentRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.CourseAssignmentEntity;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.CourseAssignmentMapper;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.CourseAssignmentJpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CourseAssignmentRepositoryAdapter implements CourseAssignmentRepositoryPort {
    
    private final CourseAssignmentJpaRepository jpaRepository;
    
    @Override
    public CourseAssignment save(CourseAssignment courseAssignment) {
        CourseAssignmentEntity entity = CourseAssignmentMapper.toEntity(courseAssignment);
        entity = jpaRepository.save(entity);
        return CourseAssignmentMapper.toDomain(entity);
    }
    
    @Override
    public List<CourseAssignment> findAll() {
        return jpaRepository.findAll().stream()
                .map(CourseAssignmentMapper::toDomain)
                .toList();
    }
    
    @Override
    public CourseAssignment findById(Long id) {
        Optional<CourseAssignmentEntity> entity = jpaRepository.findById(id);
        return entity.map(CourseAssignmentMapper::toDomain).orElse(null);
    }
    
    @Override
    public List<CourseAssignment> findByIsAssignedFalse() {
        return jpaRepository.findByIsAssignedFalse().stream()
                .map(CourseAssignmentMapper::toDomain)
                .toList();
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
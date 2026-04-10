package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.TeacherAvailabilityRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.TeacherAvailabilityEntity;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.TeacherAvailabilityMapper;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.TeacherAvailabilityJpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TeacherAvailabilityRepositoryAdapter implements TeacherAvailabilityRepositoryPort {
    
    private final TeacherAvailabilityJpaRepository jpaRepository;
    
    @Override
    public TeacherAvailability save(TeacherAvailability teacherAvailability) {
        TeacherAvailabilityEntity entity = TeacherAvailabilityMapper.toEntity(teacherAvailability);
        entity = jpaRepository.save(entity);
        return TeacherAvailabilityMapper.toDomain(entity);
    }
    
    @Override
    public List<TeacherAvailability> findAll() {
        return jpaRepository.findAll().stream()
                .map(TeacherAvailabilityMapper::toDomain)
                .toList();
    }
    
    @Override
    public TeacherAvailability findById(Long id) {
        Optional<TeacherAvailabilityEntity> entity = jpaRepository.findById(id);
        return entity.map(TeacherAvailabilityMapper::toDomain).orElse(null);
    }
    
    @Override
    public List<TeacherAvailability> findByTeacherId(Long teacherId) {
        return jpaRepository.findAll().stream()
                .filter(e -> e.getIdTeacher().equals(teacherId))
                .map(TeacherAvailabilityMapper::toDomain)
                .toList();
    }
    
    @Override
    public List<TeacherAvailability> findByTeacherIdAndWeekDay(Long teacherId, Long weekDayId) {
        return jpaRepository.findAll().stream()
                .filter(e -> e.getIdTeacher().equals(teacherId) && e.getIdWeekDay().equals(weekDayId))
                .map(TeacherAvailabilityMapper::toDomain)
                .toList();
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
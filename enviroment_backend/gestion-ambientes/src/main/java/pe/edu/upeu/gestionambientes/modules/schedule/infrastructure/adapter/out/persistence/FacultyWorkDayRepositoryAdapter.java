package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.FacultyWorkDayRepositoryPort;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyWorkDayEntity;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyWorkDayMapper;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.FacultyWorkDayJpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class FacultyWorkDayRepositoryAdapter implements FacultyWorkDayRepositoryPort {
    
    private final FacultyWorkDayJpaRepository jpaRepository;
    
    @Override
    public FacultyWorkDay save(FacultyWorkDay facultyWorkDay) {
        FacultyWorkDayEntity entity = FacultyWorkDayMapper.toEntity(facultyWorkDay);
        entity = jpaRepository.save(entity);
        return FacultyWorkDayMapper.toDomain(entity);
    }
    
    @Override
    public List<FacultyWorkDay> findAll() {
        return jpaRepository.findAll().stream()
                .map(FacultyWorkDayMapper::toDomain)
                .toList();
    }
    
    @Override
    public FacultyWorkDay findById(Long id) {
        Optional<FacultyWorkDayEntity> entity = jpaRepository.findById(id);
        return entity.map(FacultyWorkDayMapper::toDomain).orElse(null);
    }
    
    @Override
    public List<FacultyWorkDay> findByIdProfessionalSchool(Integer professionalSchoolId) {
        return jpaRepository.findByIdProfessionalSchool(professionalSchoolId).stream()
                .map(FacultyWorkDayMapper::toDomain)
                .toList();
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.FacultyWorkDayEntity;

import java.util.List;

public interface FacultyWorkDayJpaRepository extends JpaRepository<FacultyWorkDayEntity, Long> {
    List<FacultyWorkDayEntity> findByIdProfessionalSchool(Integer professionalSchoolId);
}
package pe.edu.upeu.gestionambientes.modules.schedule.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.FacultyWorkDayUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out.FacultyWorkDayRepositoryPort;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FacultyWorkDayService implements FacultyWorkDayUseCase {

    private final FacultyWorkDayRepositoryPort repositoryPort;

    @Override
    public FacultyWorkDay create(FacultyWorkDay facultyWorkDay) {
        return repositoryPort.save(facultyWorkDay);
    }

    @Override
    public FacultyWorkDay update(Long id, FacultyWorkDay facultyWorkDay) {
        FacultyWorkDay existing = repositoryPort.findById(id);
        if (existing == null) {
            throw new RuntimeException("FacultyWorkDay not found with id: " + id);
        }
        facultyWorkDay.setIdWorkDay(id);
        return repositoryPort.save(facultyWorkDay);
    }

    @Override
    public void delete(Long id) {
        repositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyWorkDay findById(Long id) {
        return repositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyWorkDay> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyWorkDay> findByProfessionalSchool(Integer professionalSchoolId) {
        return repositoryPort.findByIdProfessionalSchool(professionalSchoolId);
    }
}
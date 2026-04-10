package pe.edu.upeu.gestionambientes.modules.incident.infrastructure.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.gestionambientes.modules.incident.domain.model.Incident;
import pe.edu.upeu.gestionambientes.modules.incident.domain.port.IncidentRepository;
import pe.edu.upeu.gestionambientes.modules.incident.infrastructure.repository.jpa.IncidentJpaRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class IncidentRepositoryAdapter implements IncidentRepository {
    
    private final IncidentJpaRepository jpaRepository;
    
    @Override
    @Transactional
    public Incident save(Incident incident) {
        return jpaRepository.save(incident);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Incident> findById(Long id) {
        return jpaRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Incident> findAll() {
        return jpaRepository.findAll();
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

package pe.edu.upeu.gestionambientes.modules.schedule.domain.port.out;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TypeHour;

import java.util.List;
import java.util.Optional;

public interface TypeHourRepositoryPort {
    TypeHour save(TypeHour typeHour);
    Optional<TypeHour> findById(Long id);
    List<TypeHour> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}

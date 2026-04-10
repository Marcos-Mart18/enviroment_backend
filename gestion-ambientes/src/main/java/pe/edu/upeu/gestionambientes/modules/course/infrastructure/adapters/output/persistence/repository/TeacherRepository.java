package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;

public interface TeacherRepository extends JpaRepository<TeacherEntity, Long> {
}

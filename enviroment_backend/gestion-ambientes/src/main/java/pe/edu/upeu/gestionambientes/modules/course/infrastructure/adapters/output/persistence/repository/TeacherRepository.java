package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;

import java.util.List;

public interface TeacherRepository extends JpaRepository<TeacherEntity, Long> {
    /**
     * Find teachers by full name (name + last_name) using ILIKE for case-insensitive match.
     * @param fullName The full name to search for (supports partial matches)
     * @return List of matching teachers
     */
    @Query("SELECT t FROM TeacherEntity t WHERE LOWER(CONCAT(COALESCE(t.name, ''), ' ', COALESCE(t.lastName, ''))) LIKE LOWER(CONCAT('%', :fullName, '%'))")
    List<TeacherEntity> findByFullNameContainingIgnoreCase(@Param("fullName") String fullName);
}

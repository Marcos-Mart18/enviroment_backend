package pe.edu.upeu.gestionambientes.contracts.course;

import pe.edu.upeu.gestionambientes.contracts.dto.CourseOutline;

import java.util.List;
import java.util.Optional;

/**
 * Describes the minimal collaboration surface that other modules need from the
 * course catalog. Real implementations will live inside {@code microservice-course-management}
 * while Feign adapters can continue to satisfy these methods whenever the
 * {@code legacy-feign} profile is enabled.
 */
public interface CourseCatalogFacade {

    Optional<CourseOutline> findByCode(String courseCode);

    List<CourseOutline> findByInstructorId(Long instructorId);
}

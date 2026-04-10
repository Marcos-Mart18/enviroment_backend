package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CoursePersistenceMapper {

    CourseEntity toEntity(Course course);

    Course toDomain(CourseEntity entity);

    List<Course> toDomainList(List<CourseEntity> entities);
}

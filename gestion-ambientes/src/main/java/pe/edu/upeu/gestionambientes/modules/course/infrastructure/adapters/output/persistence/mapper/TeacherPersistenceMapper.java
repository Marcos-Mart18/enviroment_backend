package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherPersistenceMapper {

    TeacherEntity toEntity(Teacher teacher);

    Teacher toDomain(TeacherEntity entity);

    List<Teacher> toDomainList(List<TeacherEntity> entities);
}

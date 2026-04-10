package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseAssignmentEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseAssignmentPersistenceMapper {

    @Mapping(target = "teacher", source = "teacher", qualifiedByName = "mapTeacherToEntity")
    CourseAssignmentEntity toEntity(CourseAssignment courseAssignment);

    @Mapping(target = "teacher", source = "teacher", qualifiedByName = "mapTeacherToDomain")
    CourseAssignment toDomain(CourseAssignmentEntity entity);

    List<CourseAssignment> toDomainList(List<CourseAssignmentEntity> entities);

    @Named("mapTeacherToEntity")
    default TeacherEntity mapTeacherToEntity(Teacher teacher) {
        if (teacher == null) {
            return null;
        }
        TeacherEntity entity = new TeacherEntity();
        entity.setIdTeacher(teacher.getIdTeacher());
        entity.setName(teacher.getName());
        entity.setLastName(teacher.getLastName());
        entity.setEmail(teacher.getEmail());
        entity.setIsActive(teacher.getIsActive());
        return entity;
    }

    @Named("mapTeacherToDomain")
    default Teacher mapTeacherToDomain(TeacherEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Teacher(entity.getIdTeacher(), entity.getName(), entity.getLastName(), entity.getEmail());
    }
}
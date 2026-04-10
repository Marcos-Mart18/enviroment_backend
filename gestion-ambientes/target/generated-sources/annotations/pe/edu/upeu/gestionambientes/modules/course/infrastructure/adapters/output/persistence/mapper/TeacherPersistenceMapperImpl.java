package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class TeacherPersistenceMapperImpl implements TeacherPersistenceMapper {

    @Override
    public TeacherEntity toEntity(Teacher teacher) {
        if ( teacher == null ) {
            return null;
        }

        TeacherEntity teacherEntity = new TeacherEntity();

        teacherEntity.setIdTeacher( teacher.getIdTeacher() );
        teacherEntity.setName( teacher.getName() );
        teacherEntity.setLastName( teacher.getLastName() );
        teacherEntity.setFullName( teacher.getFullName() );
        teacherEntity.setEmail( teacher.getEmail() );
        teacherEntity.setIsActive( teacher.getIsActive() );

        return teacherEntity;
    }

    @Override
    public Teacher toDomain(TeacherEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Teacher teacher = new Teacher();

        teacher.setIdTeacher( entity.getIdTeacher() );
        teacher.setName( entity.getName() );
        teacher.setLastName( entity.getLastName() );
        teacher.setFullName( entity.getFullName() );
        teacher.setEmail( entity.getEmail() );
        teacher.setIsActive( entity.getIsActive() );

        return teacher;
    }

    @Override
    public List<Teacher> toDomainList(List<TeacherEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Teacher> list = new ArrayList<Teacher>( entities.size() );
        for ( TeacherEntity teacherEntity : entities ) {
            list.add( toDomain( teacherEntity ) );
        }

        return list;
    }
}

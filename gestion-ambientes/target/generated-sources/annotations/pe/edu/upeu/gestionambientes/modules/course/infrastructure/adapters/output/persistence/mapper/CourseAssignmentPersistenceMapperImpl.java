package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseAssignmentEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class CourseAssignmentPersistenceMapperImpl implements CourseAssignmentPersistenceMapper {

    @Override
    public CourseAssignmentEntity toEntity(CourseAssignment courseAssignment) {
        if ( courseAssignment == null ) {
            return null;
        }

        CourseAssignmentEntity courseAssignmentEntity = new CourseAssignmentEntity();

        courseAssignmentEntity.setTeacher( mapTeacherToEntity( courseAssignment.getTeacher() ) );
        courseAssignmentEntity.setIdAssignment( courseAssignment.getIdAssignment() );

        return courseAssignmentEntity;
    }

    @Override
    public CourseAssignment toDomain(CourseAssignmentEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CourseAssignment courseAssignment = new CourseAssignment();

        courseAssignment.setTeacher( mapTeacherToDomain( entity.getTeacher() ) );
        courseAssignment.setIdAssignment( entity.getIdAssignment() );

        return courseAssignment;
    }

    @Override
    public List<CourseAssignment> toDomainList(List<CourseAssignmentEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CourseAssignment> list = new ArrayList<CourseAssignment>( entities.size() );
        for ( CourseAssignmentEntity courseAssignmentEntity : entities ) {
            list.add( toDomain( courseAssignmentEntity ) );
        }

        return list;
    }
}

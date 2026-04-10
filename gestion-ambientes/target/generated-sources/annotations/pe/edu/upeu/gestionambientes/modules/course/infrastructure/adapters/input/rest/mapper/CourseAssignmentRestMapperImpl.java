package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseAssignmentCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseAssignmentResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class CourseAssignmentRestMapperImpl implements CourseAssignmentRestMapper {

    @Override
    public CourseAssignment toCourseAssignment(CourseAssignmentCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        CourseAssignment courseAssignment = new CourseAssignment();

        courseAssignment.setTeacher( mapIdToTeacher( request.getIdTeacher() ) );
        courseAssignment.setIdTeacher( request.getIdTeacher() );

        return courseAssignment;
    }

    @Override
    public CourseAssignmentResponse toCourseAssignmentResponse(CourseAssignment courseAssignment) {
        if ( courseAssignment == null ) {
            return null;
        }

        CourseAssignmentResponse courseAssignmentResponse = new CourseAssignmentResponse();

        courseAssignmentResponse.setIdAssignment( courseAssignment.getIdAssignment() );
        courseAssignmentResponse.setIdTeacher( courseAssignment.getIdTeacher() );

        return courseAssignmentResponse;
    }

    @Override
    public List<CourseAssignmentResponse> toCourseAssignmentResponseList(List<CourseAssignment> courseAssignments) {
        if ( courseAssignments == null ) {
            return null;
        }

        List<CourseAssignmentResponse> list = new ArrayList<CourseAssignmentResponse>( courseAssignments.size() );
        for ( CourseAssignment courseAssignment : courseAssignments ) {
            list.add( toCourseAssignmentResponse( courseAssignment ) );
        }

        return list;
    }
}

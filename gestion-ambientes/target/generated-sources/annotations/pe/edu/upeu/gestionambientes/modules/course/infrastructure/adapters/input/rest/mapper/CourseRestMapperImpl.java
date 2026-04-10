package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class CourseRestMapperImpl implements CourseRestMapper {

    @Override
    public Course toCourse(CourseCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Course course = new Course();

        course.setName( request.getName() );
        course.setCode( request.getCode() );
        course.setTotalHours( request.getTotalHours() );

        return course;
    }

    @Override
    public CourseResponse toCourseResponse(Course course) {
        if ( course == null ) {
            return null;
        }

        CourseResponse courseResponse = new CourseResponse();

        courseResponse.setIdCourse( course.getIdCourse() );
        courseResponse.setCode( course.getCode() );
        courseResponse.setName( course.getName() );
        courseResponse.setTotalHours( course.getTotalHours() );

        return courseResponse;
    }

    @Override
    public List<CourseResponse> toCourseResponseList(List<Course> courses) {
        if ( courses == null ) {
            return null;
        }

        List<CourseResponse> list = new ArrayList<CourseResponse>( courses.size() );
        for ( Course course : courses ) {
            list.add( toCourseResponse( course ) );
        }

        return list;
    }
}

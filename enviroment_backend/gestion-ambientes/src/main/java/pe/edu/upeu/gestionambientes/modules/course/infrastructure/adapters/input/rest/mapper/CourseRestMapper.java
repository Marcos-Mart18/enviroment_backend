package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseRestMapper {

    Course toCourse(CourseCreateRequest request);

    CourseResponse toCourseResponse(Course course);

    List<CourseResponse> toCourseResponseList(List<Course> courses);
}

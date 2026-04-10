package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseAssignmentCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseAssignmentResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseAssignmentRestMapper {

    @Mapping(target = "teacher", source = "idTeacher", qualifiedByName = "mapIdToTeacher")
    CourseAssignment toCourseAssignment(CourseAssignmentCreateRequest request);

    CourseAssignmentResponse toCourseAssignmentResponse(CourseAssignment courseAssignment);

    List<CourseAssignmentResponse> toCourseAssignmentResponseList(List<CourseAssignment> courseAssignments);

    @Named("mapIdToTeacher")
    default Teacher mapIdToTeacher(Long idTeacher) {
        if (idTeacher == null) {
            return null;
        }
        Teacher teacher = new Teacher();
        teacher.setIdTeacher(idTeacher);
        return teacher;
    }
}
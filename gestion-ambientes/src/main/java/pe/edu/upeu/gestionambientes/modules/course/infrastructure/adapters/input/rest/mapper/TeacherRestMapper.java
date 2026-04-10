package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.TeacherCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.TeacherResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeacherRestMapper {

    Teacher toTeacher(TeacherCreateRequest request);

    TeacherResponse toTeacherResponse(Teacher teacher);

    List<TeacherResponse> toTeacherResponseList(List<Teacher> teachers);
}

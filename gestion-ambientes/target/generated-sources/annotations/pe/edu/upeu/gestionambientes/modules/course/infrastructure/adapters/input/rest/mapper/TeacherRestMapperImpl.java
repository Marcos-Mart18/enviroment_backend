package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.TeacherCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.TeacherResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class TeacherRestMapperImpl implements TeacherRestMapper {

    @Override
    public Teacher toTeacher(TeacherCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Teacher teacher = new Teacher();

        teacher.setName( request.getName() );
        teacher.setLastName( request.getLastName() );
        teacher.setEmail( request.getEmail() );

        return teacher;
    }

    @Override
    public TeacherResponse toTeacherResponse(Teacher teacher) {
        if ( teacher == null ) {
            return null;
        }

        TeacherResponse teacherResponse = new TeacherResponse();

        teacherResponse.setIdTeacher( teacher.getIdTeacher() );
        teacherResponse.setName( teacher.getName() );
        teacherResponse.setLastName( teacher.getLastName() );
        teacherResponse.setFullName( teacher.getFullName() );
        teacherResponse.setEmail( teacher.getEmail() );
        teacherResponse.setIsActive( teacher.getIsActive() );

        return teacherResponse;
    }

    @Override
    public List<TeacherResponse> toTeacherResponseList(List<Teacher> teachers) {
        if ( teachers == null ) {
            return null;
        }

        List<TeacherResponse> list = new ArrayList<TeacherResponse>( teachers.size() );
        for ( Teacher teacher : teachers ) {
            list.add( toTeacherResponse( teacher ) );
        }

        return list;
    }
}

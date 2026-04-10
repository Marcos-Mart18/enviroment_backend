package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.CourseAssignmentServicePort;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper.CourseAssignmentRestMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseAssignmentCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseAssignmentResponse;

import java.util.List;

@RestController
@RequestMapping("/course-assignment")
public class CourseAssignmentRestAdapter {

    private final CourseAssignmentServicePort servicePort;
    private final CourseAssignmentRestMapper restMapper;

    public CourseAssignmentRestAdapter(CourseAssignmentServicePort servicePort,
                                       CourseAssignmentRestMapper restMapper) {
        this.servicePort = servicePort;
        this.restMapper = restMapper;
    }

    @GetMapping("/v1/api")
    public List<CourseAssignmentResponse> findAll() {
        return restMapper.toCourseAssignmentResponseList(servicePort.findAll());
    }

    @GetMapping("/v1/api/{id}")
    public CourseAssignmentResponse findById(@PathVariable Long id) {
        return restMapper.toCourseAssignmentResponse(servicePort.findById(id));
    }

    @GetMapping("/v1/api/teacher/{teacherId}/group/{groupId}")
    public CourseAssignmentResponse findByTeacherAndGroup(@PathVariable("teacherId") Long teacherId,
                                                           @PathVariable("groupId") Long groupId) {
        // Temporalmente deshabilitado - el puerto no soporta este método
        throw new UnsupportedOperationException("Método no implementado temporalmente");
    }

    @PostMapping("/v1/api")
    public ResponseEntity<CourseAssignmentResponse> save(@Valid @RequestBody CourseAssignmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restMapper.toCourseAssignmentResponse(servicePort.save(restMapper.toCourseAssignment(request))));
    }

    @DeleteMapping("/v1/api/{id}")
    public void delete(@PathVariable("id") Long id) {
        servicePort.deleteById(id);
    }
}

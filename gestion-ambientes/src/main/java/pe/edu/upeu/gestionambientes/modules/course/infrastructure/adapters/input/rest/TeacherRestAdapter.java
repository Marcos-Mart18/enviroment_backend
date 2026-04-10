package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.TeacherServicePort;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper.TeacherRestMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.TeacherCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.TeacherResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teachers")
public class TeacherRestAdapter {

    private final TeacherServicePort servicePort;
    private final TeacherRestMapper restMapper;

    public TeacherRestAdapter(TeacherServicePort servicePort, TeacherRestMapper restMapper) {
        this.servicePort = servicePort;
        this.restMapper = restMapper;
    }

    @GetMapping
    public List<TeacherResponse> findAll() {
        return restMapper.toTeacherResponseList(servicePort.findAll());
    }

    @GetMapping("/v1/api/{id}")
    public TeacherResponse findById(@PathVariable("id") Long id) {
        return restMapper.toTeacherResponse(servicePort.findById(id));
    }

    @PostMapping("/v1/api")
    public ResponseEntity<TeacherResponse> save(@Valid @RequestBody TeacherCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restMapper.toTeacherResponse(servicePort.save(restMapper.toTeacher(request))));
    }

    @PutMapping("/v1/api/{id}")
    public TeacherResponse update(@PathVariable("id") Long id, @Valid @RequestBody TeacherCreateRequest request) {
        return restMapper.toTeacherResponse(servicePort.update(id, restMapper.toTeacher(request)));
    }

    @DeleteMapping("/v1/api/{id}")
    public void delete(@PathVariable("id") Long id) {
        servicePort.deleteById(id);
    }
}

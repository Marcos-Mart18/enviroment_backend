package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.CourseServicePort;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper.CourseRestMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.CourseCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.CourseResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseRestAdapter {

    private static final Logger log = LoggerFactory.getLogger(CourseRestAdapter.class);
    private final CourseServicePort servicePort;
    private final CourseRestMapper restMapper;

    public CourseRestAdapter(CourseServicePort servicePort, CourseRestMapper restMapper) {
        log.info(">>> CourseRestAdapter CONSTRUCTOR called - servicePort: {}, restMapper: {}", servicePort, restMapper);
        this.servicePort = servicePort;
        this.restMapper = restMapper;
        log.info(">>> CourseRestAdapter CONSTRUCTOR completed");
    }

    @GetMapping
    public List<CourseResponse> findAll() {
        log.info(">>> findAll() called - START");
        try {
            log.info(">>> About to call servicePort.findAll()");
            var result = servicePort.findAll();
            log.info(">>> servicePort.findAll() returned {} courses", result.size());
            log.info(">>> About to call restMapper.toCourseResponseList()");
            var response = restMapper.toCourseResponseList(result);
            log.info(">>> Mapper returned {} responses", response.size());
            log.info(">>> findAll() - END SUCCESS");
            return response;
        } catch (Exception e) {
            log.error(">>> ERROR in findAll(): ", e);
            log.info(">>> findAll() - END WITH ERROR");
            throw e;
        }
    }

    @GetMapping("/{id}")
    public CourseResponse findById(@PathVariable("id") Long id) {
        return restMapper.toCourseResponse(servicePort.findById(id));
    }

    @PostMapping
    public ResponseEntity<CourseResponse> save(@Valid @RequestBody CourseCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restMapper.toCourseResponse(servicePort.save(restMapper.toCourse(request))));
    }

    @PutMapping("/{id}")
    public CourseResponse update(@PathVariable("id") Long id, @Valid @RequestBody CourseCreateRequest request) {
        return restMapper.toCourseResponse(servicePort.update(id, restMapper.toCourse(request)));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        servicePort.deleteById(id);
    }
}

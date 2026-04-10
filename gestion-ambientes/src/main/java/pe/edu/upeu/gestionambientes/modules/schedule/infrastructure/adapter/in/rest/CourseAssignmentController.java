package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.CourseAssignmentUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.CourseAssignmentRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.CourseAssignmentResponse;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper.CourseAssignmentDtoMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/course-assignments")
@RequiredArgsConstructor
public class CourseAssignmentController {
    
    private final CourseAssignmentUseCase useCase;
    private final CourseAssignmentDtoMapper mapper;

    @PostMapping
    public ResponseEntity<CourseAssignmentResponse> create(@Valid @RequestBody CourseAssignmentRequest request) {
        var domain = mapper.toDomain(request);
        var created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseAssignmentResponse> findById(@PathVariable Long id) {
        CourseAssignmentResponse response = mapper.toResponse(useCase.findById(id));
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CourseAssignmentResponse>> findAll() {
        var result = useCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<CourseAssignmentResponse>> findPending() {
        var result = useCase.findPending().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseAssignmentResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseAssignmentRequest request) {
        var domain = mapper.toDomain(request);
        var updated = useCase.update(id, domain);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
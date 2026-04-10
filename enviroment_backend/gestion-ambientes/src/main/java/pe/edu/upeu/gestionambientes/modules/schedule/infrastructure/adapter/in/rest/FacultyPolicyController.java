package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.FacultyPolicyUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyPolicyRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyPolicyResponse;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper.FacultyPolicyDtoMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/faculty-policies")
@RequiredArgsConstructor
public class FacultyPolicyController {
    
    private final FacultyPolicyUseCase useCase;
    private final FacultyPolicyDtoMapper mapper;

    @PostMapping
    public ResponseEntity<FacultyPolicyResponse> create(@Valid @RequestBody FacultyPolicyRequest request) {
        var domain = mapper.toDomain(request);
        var created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacultyPolicyResponse> findById(@PathVariable Long id) {
        FacultyPolicyResponse response = mapper.toResponse(useCase.findById(id));
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<FacultyPolicyResponse>> findAll() {
        var result = useCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/active")
    public ResponseEntity<FacultyPolicyResponse> findActive() {
        FacultyPolicyResponse response = mapper.toResponse(useCase.findActive());
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacultyPolicyResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody FacultyPolicyRequest request) {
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
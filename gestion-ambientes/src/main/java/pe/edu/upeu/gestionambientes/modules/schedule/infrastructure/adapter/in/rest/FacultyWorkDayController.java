package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.FacultyWorkDayUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyWorkDayRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyWorkDayResponse;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper.FacultyWorkDayDtoMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/faculty-work-days")
@RequiredArgsConstructor
public class FacultyWorkDayController {
    
    private final FacultyWorkDayUseCase useCase;
    private final FacultyWorkDayDtoMapper mapper;

    @PostMapping
    public ResponseEntity<FacultyWorkDayResponse> create(@Valid @RequestBody FacultyWorkDayRequest request) {
        var domain = mapper.toDomain(request);
        var created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacultyWorkDayResponse> findById(@PathVariable Long id) {
        FacultyWorkDayResponse response = mapper.toResponse(useCase.findById(id));
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<FacultyWorkDayResponse>> findAll() {
        var result = useCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/professional-school/{professionalSchoolId}")
    public ResponseEntity<List<FacultyWorkDayResponse>> findByProfessionalSchool(@PathVariable Integer professionalSchoolId) {
        var result = useCase.findByProfessionalSchool(professionalSchoolId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacultyWorkDayResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody FacultyWorkDayRequest request) {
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
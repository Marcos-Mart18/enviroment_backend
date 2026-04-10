package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.port.in.TeacherAvailabilityUseCase;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.TeacherAvailabilityRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.TeacherAvailabilityResponse;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper.TeacherAvailabilityDtoMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/teacher-availabilities")
@RequiredArgsConstructor
public class TeacherAvailabilityController {
    
    private final TeacherAvailabilityUseCase useCase;
    private final TeacherAvailabilityDtoMapper mapper;

    @PostMapping
    public ResponseEntity<TeacherAvailabilityResponse> create(@Valid @RequestBody TeacherAvailabilityRequest request) {
        var domain = mapper.toDomain(request);
        var created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherAvailabilityResponse> findById(@PathVariable Long id) {
        TeacherAvailabilityResponse response = mapper.toResponse(useCase.findById(id));
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<TeacherAvailabilityResponse>> findAll() {
        var result = useCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<TeacherAvailabilityResponse>> findByTeacherId(@PathVariable Long teacherId) {
        var result = useCase.findByTeacherId(teacherId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/teacher/{teacherId}/week-day/{weekDayId}")
    public ResponseEntity<List<TeacherAvailabilityResponse>> findByTeacherIdAndWeekDay(
            @PathVariable Long teacherId,
            @PathVariable Long weekDayId) {
        var result = useCase.findByTeacherIdAndWeekDay(teacherId, weekDayId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherAvailabilityResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody TeacherAvailabilityRequest request) {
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
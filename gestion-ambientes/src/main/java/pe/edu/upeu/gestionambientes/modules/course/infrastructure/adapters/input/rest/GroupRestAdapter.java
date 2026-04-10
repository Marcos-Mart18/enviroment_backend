package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.input.GroupServicePort;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper.GroupRestMapper;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.GroupCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.GroupResponse;

import java.util.List;

@RestController
@RequestMapping("/group")
public class GroupRestAdapter {

    private final GroupServicePort servicePort;
    private final GroupRestMapper restMapper;

    public GroupRestAdapter(GroupServicePort servicePort, GroupRestMapper restMapper) {
        this.servicePort = servicePort;
        this.restMapper = restMapper;
    }

    @GetMapping("/v1/api")
    public List<GroupResponse> findAll() {
        return restMapper.toGroupResponseList(servicePort.findAll());
    }

    @GetMapping("/v1/api/{id}")
    public GroupResponse findById(@PathVariable("id") Long id) {
        return restMapper.toGroupResponse(servicePort.findById(id));
    }

    @PostMapping("/v1/api")
    public ResponseEntity<GroupResponse> save(@Valid @RequestBody GroupCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restMapper.toGroupResponse(servicePort.save(restMapper.toGroup(request))));
    }

    @PutMapping("/v1/api/{id}")
    public GroupResponse update(@PathVariable("id") Long id, @Valid @RequestBody GroupCreateRequest request) {
        return restMapper.toGroupResponse(servicePort.update(id, restMapper.toGroup(request)));
    }

    @DeleteMapping("/v1/api/{id}")
    public void delete(@PathVariable("id") Long id) {
        servicePort.deleteById(id);
    }
}

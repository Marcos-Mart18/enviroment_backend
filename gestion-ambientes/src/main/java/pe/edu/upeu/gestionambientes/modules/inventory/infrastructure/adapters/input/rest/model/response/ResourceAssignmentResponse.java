package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.input.rest.model.response;

import lombok.Data;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.Resource;

@Data
public class ResourceAssignmentResponse {
    private Long idResourceAssignment;
    private Long idAcademicSpace;
    private Resource resource;
}

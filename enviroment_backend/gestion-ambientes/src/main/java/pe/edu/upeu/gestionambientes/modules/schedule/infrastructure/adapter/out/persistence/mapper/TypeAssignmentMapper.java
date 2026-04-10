package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TypeAssignment;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.TypeAssignmentEntity;

@Component
public class TypeAssignmentMapper {
    
    public TypeAssignment toDomain(TypeAssignmentEntity entity) {
        if (entity == null) {
            return null;
        }
        return TypeAssignment.builder()
                .idTypeAssignment(entity.getIdTypeAssignment())
                .name(entity.getName())
                .isActive(entity.getIsActive())
                .build();
    }
    
    public TypeAssignmentEntity toEntity(TypeAssignment domain) {
        if (domain == null) {
            return null;
        }
        return TypeAssignmentEntity.builder()
                .idTypeAssignment(domain.getIdTypeAssignment())
                .name(domain.getName())
                .isActive(domain.getIsActive())
                .build();
    }
}

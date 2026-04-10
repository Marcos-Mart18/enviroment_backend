package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.GroupEntity;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GroupPersistenceMapper {

    // Cycle mappings removed - no cycle table in new schema
    GroupEntity toEntity(Group group);

    Group toDomain(GroupEntity entity);

    List<Group> toDomainList(List<GroupEntity> entities);
}

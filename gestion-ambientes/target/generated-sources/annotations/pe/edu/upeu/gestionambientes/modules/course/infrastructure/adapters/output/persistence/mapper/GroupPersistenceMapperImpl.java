package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.GroupEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class GroupPersistenceMapperImpl implements GroupPersistenceMapper {

    @Override
    public GroupEntity toEntity(Group group) {
        if ( group == null ) {
            return null;
        }

        GroupEntity groupEntity = new GroupEntity();

        groupEntity.setIdGroup( group.getIdGroup() );
        groupEntity.setGroupNumber( group.getGroupNumber() );
        if ( group.hasCapacity() ) {
            groupEntity.setCapacity( group.getCapacity() );
        }

        return groupEntity;
    }

    @Override
    public Group toDomain(GroupEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Group group = new Group();

        group.setIdGroup( entity.getIdGroup() );
        group.setGroupNumber( entity.getGroupNumber() );
        group.setCapacity( entity.getCapacity() );

        return group;
    }

    @Override
    public List<Group> toDomainList(List<GroupEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Group> list = new ArrayList<Group>( entities.size() );
        for ( GroupEntity groupEntity : entities ) {
            list.add( toDomain( groupEntity ) );
        }

        return list;
    }
}

package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.request.GroupCreateRequest;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response.GroupResponse;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:45-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class GroupRestMapperImpl implements GroupRestMapper {

    @Override
    public Group toGroup(GroupCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Group group = new Group();

        group.setGroupNumber( request.getGroupNumber() );
        group.setCapacity( request.getCapacity() );

        return group;
    }

    @Override
    public GroupResponse toGroupResponse(Group group) {
        if ( group == null ) {
            return null;
        }

        GroupResponse groupResponse = new GroupResponse();

        groupResponse.setIdGroup( group.getIdGroup() );
        groupResponse.setGroupNumber( group.getGroupNumber() );
        if ( group.hasCapacity() ) {
            groupResponse.setCapacity( group.getCapacity() );
        }

        return groupResponse;
    }

    @Override
    public List<GroupResponse> toGroupResponseList(List<Group> groups) {
        if ( groups == null ) {
            return null;
        }

        List<GroupResponse> list = new ArrayList<GroupResponse>( groups.size() );
        for ( Group group : groups ) {
            list.add( toGroupResponse( group ) );
        }

        return list;
    }
}

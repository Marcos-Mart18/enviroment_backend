package pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.inventory.domain.model.CategoryResource;
import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.entity.CategoryResourceEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:47-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class CategoryResourcePersistenceMapperImpl implements CategoryResourcePersistenceMapper {

    @Override
    public CategoryResourceEntity toEntity(CategoryResource model) {
        if ( model == null ) {
            return null;
        }

        CategoryResourceEntity.CategoryResourceEntityBuilder categoryResourceEntity = CategoryResourceEntity.builder();

        categoryResourceEntity.idCategoryResource( model.getIdCategoryResource() );
        categoryResourceEntity.name( model.getName() );
        categoryResourceEntity.isActive( model.getIsActive() );

        return categoryResourceEntity.build();
    }

    @Override
    public CategoryResource toModel(CategoryResourceEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CategoryResource.CategoryResourceBuilder categoryResource = CategoryResource.builder();

        categoryResource.idCategoryResource( entity.getIdCategoryResource() );
        categoryResource.name( entity.getName() );
        categoryResource.isActive( entity.getIsActive() );

        return categoryResource.build();
    }

    @Override
    public List<CategoryResource> toModelList(List<CategoryResourceEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CategoryResource> list = new ArrayList<CategoryResource>( entities.size() );
        for ( CategoryResourceEntity categoryResourceEntity : entities ) {
            list.add( toModel( categoryResourceEntity ) );
        }

        return list;
    }
}

package nbcc.inventory.mapper;

import nbcc.inventory.dto.ProductDTO;
import nbcc.inventory.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class ProductMapper {

    public ProductMapper() {
    }

    public List<ProductDTO> toDTOs(Collection<ProductEntity> entities) {
        // return entities.stream().map( entity -> toDTO(entity)).toList();
        return entities.stream().map(this::toDTO).toList();
    }

    public Optional<ProductDTO> toDTO(Optional<ProductEntity> optionalEntity) {
        return optionalEntity.map(this::toDTO);
    }



    public ProductDTO toDTO(ProductEntity entity) {
        if(entity == null) {
            return null;
        }

        return new ProductDTO()
                .setId(entity.getId())
                .setName(entity.getProductName())
                .setDescription(entity.getDescription())
                .setPrice(entity.getPrice())
                .setQuantity(entity.getQuantity());

    }

    public ProductEntity toEntity(ProductDTO dto) {

        if (dto == null) return null;

        var entity = new ProductEntity();
        entity.setId(dto.getId());
        entity.setProductName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());

        return entity;

    }



}

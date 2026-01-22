package nbcc.inventory.repository;

import nbcc.inventory.dto.ProductDTO;
import nbcc.inventory.mapper.ProductMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJPARepository  productJPARepository;
    private final ProductMapper productMapper;

    public ProductRepositoryAdapter(ProductJPARepository productJPARepository, ProductMapper productMapper) {
        this.productJPARepository = productJPARepository;
        this.productMapper = productMapper;
    }


    @Override
    public List<ProductDTO> getAll() {
        var entities = productJPARepository.findAll();
        return productMapper.toDTOs(entities);

    }

    @Override
    public Optional<ProductDTO> get(long id) {
        var optionalEntity = productJPARepository.findById(id);
        return productMapper.toDTO(optionalEntity);
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        var entity = productMapper.toEntity(dto);
        return productMapper.toDTO(productJPARepository.save(entity));

    }

    @Override
    public ProductDTO update(ProductDTO product) {
        var entity = productMapper.toEntity(product);
        return productMapper.toDTO(productJPARepository.save(entity));
    }

    @Override
    public void delete(long id) {

    }
}



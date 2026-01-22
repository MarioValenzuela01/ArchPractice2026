package nbcc.inventory.repository;

import nbcc.inventory.dto.ProductDTO;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<ProductDTO> getAll();
    Optional<ProductDTO> get(long id);
    ProductDTO create(ProductDTO product);
    ProductDTO update(ProductDTO product);
    void delete(long id);


}

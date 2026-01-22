package nbcc.products.services;

import nbcc.inventory.dto.ProductDTO;

import java.util.Collection;
import java.util.Optional;

public interface ProductServices {

    Collection<ProductDTO> getAll();

    Optional<ProductDTO> get(Long id);

    ProductDTO create(ProductDTO productDTO);

    ProductDTO update(ProductDTO productDTO);
    void delete(Long id);


}

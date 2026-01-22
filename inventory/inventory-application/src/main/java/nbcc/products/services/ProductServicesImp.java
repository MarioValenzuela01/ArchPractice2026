package nbcc.products.services;

import nbcc.inventory.dto.ProductDTO;
import nbcc.inventory.repository.ProductRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class ProductServicesImp implements ProductServices {
    private final ProductRepository productRepository;

    public ProductServicesImp(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
    public Collection<ProductDTO> getAll() {
        return productRepository.getAll();
    }

    @Override
    public Optional<ProductDTO> get(Long id) {
        return productRepository.get(id);
    }

    @Override
    public ProductDTO create(ProductDTO productDTO) {
        return productRepository.create(productDTO);
    }

    @Override
    public ProductDTO update(ProductDTO productDTO) {
        return productRepository.update(productDTO);
    }

    @Override
    public void delete(Long id) {
        productRepository.delete(id);

    }
}

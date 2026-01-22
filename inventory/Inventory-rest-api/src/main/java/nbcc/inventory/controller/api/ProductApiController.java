package nbcc.inventory.controller.api;

import nbcc.inventory.dto.ProductDTO;
import nbcc.products.services.ProductServices;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/products")
public class ProductApiController {

    private final ProductServices productServices;
    // private final Logger logger = (Logger) LoggerFactory.getLogger(ProductApiController.class);
    private final Logger logger = LoggerFactory.getLogger(ProductApiController.class);


    public ProductApiController(ProductServices productServices) {
        this.productServices = productServices;
    }

    @GetMapping
    public ResponseEntity<@NonNull Collection<ProductDTO>> getAll() {
        try{
            return new ResponseEntity<>(productServices.getAll(), HttpStatus.OK);
        }catch (Exception e){
            logger.error("Error while getting all products", e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NonNull ProductDTO> getById(@PathVariable Long id) {
        try {
            if(id == null) {
                logger.warn("Product id is null");
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }

            var optionalProduct = productServices.get(id);
            return optionalProduct
                    .map(ProductDTO -> new ResponseEntity<>(ProductDTO, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        }catch (Exception e){
            logger.error("Error while getting product by id", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/create")
    public ResponseEntity<@NonNull ProductDTO> create(@RequestBody ProductDTO productDTO) {
        try{
            return new ResponseEntity<>(productServices.create(productDTO), HttpStatus.CREATED);

    }catch (Exception e){
        logger.error("Error while creating product", e);
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<@NonNull ProductDTO> update(@PathVariable Long id, @RequestBody ProductDTO product) {
        try{
            return new ResponseEntity<>(productServices.update(product), HttpStatus.OK);
        }catch (Exception e){
            logger.error("Error while updating product {}", product, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<@NonNull Void> delete(@PathVariable Long id) {

        try{
            if(id == null) {
                logger.warn("Product id is null");
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            productServices.delete(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch (Exception e){
            logger.error("Error while deleting product by id {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }




}

package nbcc.inventory.dto;

import java.math.BigDecimal;

public class ProductDTO {

    private long id;

    private String name;

    private String description;

    private BigDecimal price;

    private  int quantity;

    public ProductDTO() {

    }

    public long getId() {
        return id;
    }

    public ProductDTO setId(long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public ProductDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ProductDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public ProductDTO setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public int getQuantity() {
        return quantity;
    }

    public ProductDTO setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }
}

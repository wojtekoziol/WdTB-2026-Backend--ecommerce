package pl.wsb.ecommerce.order.dto;

import pl.wsb.ecommerce.order.entity.Product;
import pl.wsb.ecommerce.order.entity.ProductSize;

import java.math.BigDecimal;

public class ProductResponseDTO {

    private final Long id;
    private final String name;
    private final String description;
    private final ProductSize productSize;
    private final BigDecimal price;

    public ProductResponseDTO(Long id, String name, String description, ProductSize productSize, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.productSize = productSize;
        this.price = price;
    }

    public static ProductResponseDTO from(Product p) {
        return new ProductResponseDTO(p.getId(), p.getName(), p.getDescription(), p.getProductSize(), p.getStandard_price());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ProductSize getProductSize() {
        return productSize;
    }

    public BigDecimal getPrice() {
        return price;
    }
}

package pl.wsb.ecommerce.order.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ecommerce.order.dto.ProductResponseDTO;
import pl.wsb.ecommerce.order.entity.Product;
import pl.wsb.ecommerce.order.repository.ProductRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    public List<ProductResponseDTO> all() {
        return products.findAll().stream().map(ProductResponseDTO::from).toList();
    }

    public ProductResponseDTO byId(Long id) {
        return ProductResponseDTO.from(find(id));
    }

    // pytanie P2 z LAB 04
    public List<ProductResponseDTO> search(int minQuantity) {
        return products.findOrderedWithQuantityAtLeast(minQuantity).stream().map(ProductResponseDTO::from).toList();
    }

    private Product find(Long id) {
        return products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
}

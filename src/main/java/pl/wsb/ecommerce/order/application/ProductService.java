package pl.wsb.ecommerce.order.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ecommerce.order.dto.NewProductRequestDTO;
import pl.wsb.ecommerce.order.dto.ProductResponseDTO;
import pl.wsb.ecommerce.order.entity.Product;
import pl.wsb.ecommerce.order.repository.ProductRepository;
import pl.wsb.ecommerce.order.dto.ProductSalesResponseDTO;
import pl.wsb.ecommerce.order.repository.OrderLineRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository products;
    private final OrderLineRepository orderLines;

    public ProductService(ProductRepository products, OrderLineRepository orderLines) {
        this.products = products;
        this.orderLines = orderLines;
    }

    public List<ProductResponseDTO> all() {
        return products.findAll().stream().map(ProductResponseDTO::from).toList();
    }

    public ProductResponseDTO byId(Long id) {
        return ProductResponseDTO.from(find(id));
    }

    // investor question P2 (LAB 04)
    public List<ProductResponseDTO> search(int minQuantity) {
        return products.findOrderedWithQuantityAtLeast(minQuantity).stream().map(ProductResponseDTO::from).toList();
    }

    @Transactional
    public ProductResponseDTO add(NewProductRequestDTO request) {
        Product product = new Product(request.getDescription(), null, request.getName(), request.getProductSize(), request.getPrice());
        Product saved = products.save(product);
        return ProductResponseDTO.from(saved);
    }

    // investor question P3 (LAB 04)
    public List<ProductSalesResponseDTO> sales() {
        return orderLines.productSales().stream().map(ProductSalesResponseDTO::from).toList();
    }

    @Transactional
    public ProductResponseDTO update(Long id, NewProductRequestDTO request) {
        Product product = find(id);
        product.update(request.getName(), request.getDescription(), request.getProductSize(), request.getPrice());
        return ProductResponseDTO.from(product);
    }

    private Product find(Long id) {
        return products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
}

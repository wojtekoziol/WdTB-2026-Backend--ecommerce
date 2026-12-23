package pl.wsb.ecommerce.order.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.ecommerce.order.application.ProductService;
import pl.wsb.ecommerce.order.dto.NewProductRequestDTO;
import pl.wsb.ecommerce.order.dto.ProductResponseDTO;
import pl.wsb.ecommerce.order.dto.ProductSalesResponseDTO;
import org.springframework.web.bind.annotation.PutMapping;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products
    @GetMapping
    public List<ProductResponseDTO> all() {
        return service.all();
    }

    // GET /api/products/1
    @GetMapping("/{id}")
    public ProductResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/products/search?minQuantity=5
    @GetMapping("/search")
    public List<ProductResponseDTO> search(@RequestParam int minQuantity) {
        return service.search(minQuantity);
    }

    // POST /api/products -> 201
    @PostMapping
    public ResponseEntity<ProductResponseDTO> add(@Valid @RequestBody NewProductRequestDTO request) {
        ProductResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
    // GET /api/products/sales
    @GetMapping("/sales")
    public List<ProductSalesResponseDTO> sales() {
        return service.sales();
    }

    // PUT /api/products/1
    @PutMapping("/{id}")
    public ProductResponseDTO update(@PathVariable Long id, @Valid @RequestBody NewProductRequestDTO request) {
        return service.update(id, request);
    }

}

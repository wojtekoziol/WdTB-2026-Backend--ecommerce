package pl.wsb.ecommerce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.ecommerce.order.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select distinct p from OrderLine ol join ol.product p where ol.quantity >= :quantity")
    List<Product> findOrderedWithQuantityAtLeast(@Param("quantity") int quantity);
}

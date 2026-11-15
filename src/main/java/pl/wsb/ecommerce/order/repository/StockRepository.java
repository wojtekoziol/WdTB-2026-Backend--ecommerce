package pl.wsb.ecommerce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.ecommerce.order.entity.Stock;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Long> {
    List<Stock> findByProduct_Name(String name);
}

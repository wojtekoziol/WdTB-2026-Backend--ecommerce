package pl.wsb.ecommerce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.ecommerce.order.entity.OrderLine;

import java.util.List;

public interface OrderLineRepository extends JpaRepository<OrderLine, Long> {
    @Query("select p.name as productName, count(ol) as lineCount, sum(ol.quantity) as totalQuantity "
            + "from OrderLine ol join ol.product p group by p.name order by sum(ol.quantity) desc")
    List<ProductSales> productSales();
}

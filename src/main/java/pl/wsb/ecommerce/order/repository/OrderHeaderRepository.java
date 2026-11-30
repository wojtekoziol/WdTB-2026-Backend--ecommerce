package pl.wsb.ecommerce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.ecommerce.order.entity.OrderHeader;

import java.util.List;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Long> {
    List<OrderHeader> findByUserAccount_EmailOrderByOrderDateDesc(String email);
}

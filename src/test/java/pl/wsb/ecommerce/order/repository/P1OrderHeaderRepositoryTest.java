package pl.wsb.ecommerce.order.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.ecommerce.order.entity.OrderHeader;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1OrderHeaderRepositoryTest {

    @Autowired
    private OrderHeaderRepository orderHeaders;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie zamówienia złożył klient o podanym adresie e-mail? Od najnowszego.")
    void p1OrdersOfCustomerByEmail() {
        List<OrderHeader> found = orderHeaders.findByUserAccount_EmailOrderByOrderDateDesc("jan.nowak@example.com");

        assertThat(found).extracting(OrderHeader::getOrderDate).containsExactly(
                LocalDate.of(2026, 11, 2),
                LocalDate.of(2026, 10, 10),
                LocalDate.of(2026, 9, 15));
    }
}

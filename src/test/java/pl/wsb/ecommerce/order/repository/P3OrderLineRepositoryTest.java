package pl.wsb.ecommerce.order.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3OrderLineRepositoryTest {

    @Autowired
    private OrderLineRepository orderLines;

    @Test
    @DisplayName("P3 Ile sztuk każdego produktu sprzedano i w ilu pozycjach zamówień się pojawił? Wynik: nazwa produktu, liczba pozycji, suma sztuk, od największej liczby sztuk.")
    void p3ProductSales() {
        List<ProductSales> rows = orderLines.productSales();

        assertThat(rows).hasSize(3);
        assertThat(rows.get(0).getProductName()).isEqualTo("Skateboad");
        assertThat(rows.get(0).getLineCount()).isEqualTo(1L);
        assertThat(rows.get(0).getTotalQuantity()).isEqualTo(20L);
    }
}

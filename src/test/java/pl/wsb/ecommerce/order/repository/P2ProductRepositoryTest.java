package pl.wsb.ecommerce.order.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.ecommerce.order.entity.Product;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ProductRepositoryTest {

    @Autowired
    private ProductRepository products;

    @Test
    @DisplayName("P2 Które produkty występują w co najmniej jednej pozycji zamówienia z liczbą sztuk nie mniejszą niż podana? Każdy produkt tylko raz.")
    void p2ProductsWithQuantityAtLeast() {
        List<Product> found = products.findOrderedWithQuantityAtLeast(5);

        assertThat(found).hasSize(2);
    }
}

package pl.wsb.ecommerce.order.application;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Produkt " + id + " nie istnieje");
    }
}

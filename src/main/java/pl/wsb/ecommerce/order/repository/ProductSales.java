package pl.wsb.ecommerce.order.repository;

public interface ProductSales {
    String getProductName();

    Long getLineCount();

    Long getTotalQuantity();
}

package pl.wsb.ecommerce.order.dto;

import pl.wsb.ecommerce.order.repository.ProductSales;

public class ProductSalesResponseDTO {

    private final String productName;
    private final Long lineCount;
    private final Long totalQuantity;

    public ProductSalesResponseDTO(String productName, Long lineCount, Long totalQuantity) {
        this.productName = productName;
        this.lineCount = lineCount;
        this.totalQuantity = totalQuantity;
    }

    public static ProductSalesResponseDTO from(ProductSales s) {
        return new ProductSalesResponseDTO(s.getProductName(), s.getLineCount(), s.getTotalQuantity());
    }

    public String getProductName() {
        return productName;
    }

    public Long getLineCount() {
        return lineCount;
    }

    public Long getTotalQuantity() {
        return totalQuantity;
    }
}
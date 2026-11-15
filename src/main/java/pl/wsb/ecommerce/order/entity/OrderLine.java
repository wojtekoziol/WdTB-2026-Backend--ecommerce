package pl.wsb.ecommerce.order.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_line")
public class OrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_header_id", nullable = false)
    private OrderHeader orderHeader;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "discount_pct")
    private int discountPct;

    @Column(name = "comment", length = 255)
    private String comment;

    public OrderLine(Long id, OrderHeader orderHeader, Product product, int quantity, BigDecimal price, int discountPct, String comment) {
        this.id = id;
        this.orderHeader = orderHeader;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.discountPct = discountPct;
        this.comment = comment;
    }

    protected OrderLine() {
    }

    public Long getId() {
        return id;
    }

    public OrderHeader getOrderHeader() {
        return orderHeader;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getDiscountPct() {
        return discountPct;
    }

    public String getComment() {
        return comment;
    }
}

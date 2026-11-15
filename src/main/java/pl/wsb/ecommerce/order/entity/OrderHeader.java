package pl.wsb.ecommerce.order.entity;

import jakarta.persistence.*;
import pl.wsb.ecommerce.account.domain.UserAccount;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "order_header")
public class OrderHeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;

    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "requested_delivery_date")
    private LocalDate requestedDeliveryDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private OrderStatus status;

    @Embedded
    private ShippingAddress shippingAddress;

    @OneToMany(mappedBy = "orderHeader")
    private List<OrderLine> orderLines = new ArrayList<>();

    public OrderHeader(Long id, UserAccount userAccount, LocalDate orderDate, LocalDate requestedDeliveryDate, OrderStatus status, ShippingAddress shippingAddress) {
        this.id = id;
        this.userAccount = userAccount;
        this.orderDate = orderDate;
        this.requestedDeliveryDate = requestedDeliveryDate;
        this.status = status;
        this.shippingAddress = shippingAddress;
    }

    protected OrderHeader() {
    }

    public Long getId() {
        return id;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getRequestedDeliveryDate() {
        return requestedDeliveryDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }
}

package entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payment_registry")
public class PaymentRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_registry_id", nullable = false)
    private ProductRegistry productRegistry;

    private LocalDate paymendDate;

    @Column(nullable = false)
    private BigDecimal amount;

    private BigDecimal interestRateAmount;
    private BigDecimal debtAmount;

    private Boolean expired;

    private LocalDate paymentExpirationDate;
}

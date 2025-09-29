package entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "product_registry")
public class ProductRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long clientId;

    @Column(nullable = false)
    private Long accountId;

    @Column(nullable = false)
    private Long productId;

    private Double interestRate;

    private LocalDate openDate;

    @OneToMany(mappedBy = "productRegistry", cascade = CascadeType.ALL)
    private List<PaymentRegistry> paymentRegistries;
}
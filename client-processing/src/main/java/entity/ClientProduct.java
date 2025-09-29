package entity;

import enums.ProductStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "client_product")
public class ClientProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private LocalDateTime openDate;
    private LocalDateTime closeDate;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;
}


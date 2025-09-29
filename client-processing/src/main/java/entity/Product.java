package entity;

import enums.ProductKey;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private ProductKey key;

    private LocalDateTime createDate;

    @Column(nullable = false, unique = true)
    private String productId;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<ClientProduct> clientProducts;
}

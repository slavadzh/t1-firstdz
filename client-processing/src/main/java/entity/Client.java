package entity;

import enums.DocumentType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 12)
    private String clientId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String firstName;
    private String middleName;
    private String lastName;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private DocumentType documentType;

    private String documentId;
    private String documentPrefix;
    private String documentSuffix;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<ClientProduct> clientProducts;

}

package com.example.inventory_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Entity
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la société est requis")
    @Size(min = 2, max = 150, message = "Le nom doit contenir entre 2 et 150 caractères")
    @Column(name = "company_name", nullable = false, length = 150)
    private String companyName;

    @Size(max = 50, message = "Le numéro TVA ne peut pas dépasser 50 caractères")
    @Column(name = "tax_id", length = 50)
    private String taxId;

    @Email(message = "Format d'email invalide")
    @Column(length = 100)
    private String email;

    @Pattern(regexp = "^\\+?[0-9\\s-]{8,20}$", message = "Format de téléphone invalide")
    @Column(length = 20)
    private String phone;

    @Size(max = 255, message = "L'adresse ne peut pas dépasser 255 caractères")
    @Column(length = 255)
    private String address;

    @Size(max = 50, message = "La ville ne peut pas dépasser 50 caractères")
    @Column(length = 50)
    private String city;

    @Size(max = 20, message = "Le code postal ne peut pas dépasser 20 caractères")
    @Column(name = "postal_code", length = 20)
    private String postalCode;

    @Size(max = 50, message = "Le pays ne peut pas dépasser 50 caractères")
    @Column(length = 50)
    private String country;

    @Builder.Default
    @Column(name = "is_active")
    private Boolean active = true;

    @Column(name = "payment_terms", length = 50)
    private String paymentTerms;

    @Column(name = "credit_limit")
    private Double creditLimit;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        if (active == null) active = true;
        if (taxId != null && taxId.trim().isEmpty()) {
            taxId = null;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
        if (taxId != null && taxId.trim().isEmpty()) {
            taxId = null;
        }
    }

    public String getFormattedCreatedAt() {
        if (createdAt != null) {
            return createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        return "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return Objects.equals(id, supplier.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
package com.example.inventory_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "products",
        uniqueConstraints = @UniqueConstraint(columnNames = "sku"),
        indexes = {
                @Index(name = "idx_product_sku", columnList = "sku"),
                @Index(name = "idx_product_category", columnList = "category_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du produit est requis")
    @Size(min = 2, max = 150, message = "Le nom doit contenir entre 2 et 150 caractères")
    @Column(nullable = false, length = 150)
    private String name;

    @Size(max = 1000, message = "La description ne peut pas dépasser 1000 caractères")
    @Column(length = 1000)
    private String description;

    @NotNull(message = "Le prix est requis")
    @DecimalMin(value = "0.01", message = "Le prix doit être supérieur à 0")
    @DecimalMax(value = "999999.99", message = "Le prix ne peut pas dépasser 999999.99")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "La quantité en stock est requise")
    @Min(value = 0, message = "La quantité ne peut pas être négative")
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    @NotBlank(message = "Le SKU est requis")
    @Size(min = 3, max = 50, message = "Le SKU doit contenir entre 3 et 50 caractères")
    @Column(unique = true, nullable = false, length = 50)
    private String sku;

    @Column(name = "unit_weight")
    private Double unitWeight;

    @Column(name = "unit_measurement", length = 10)
    private String unitMeasurement;

    @Column(name = "reorder_level")
    private Integer reorderLevel;

    @Builder.Default
    @Column(name = "is_active")
    private Boolean active = true;

    @Builder.Default
    @Column(name = "is_featured")
    private Boolean featured = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        if (active == null) active = true;
        if (featured == null) featured = false;
        if (stockQuantity == null) stockQuantity = 0;
        if (reorderLevel == null) reorderLevel = 10;
    }

    public boolean isLowStock() {
        return reorderLevel != null && stockQuantity != null && stockQuantity <= reorderLevel;
    }

    public BigDecimal getTotalValue() {
        return price.multiply(BigDecimal.valueOf(stockQuantity));
    }

    public String getFormattedCreatedAt() {
        if (createdAt != null) {
            return createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        return "";
    }
}
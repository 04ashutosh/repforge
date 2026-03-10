package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "foods")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category; // NORTH_INDIAN, SOUTH_INDIAN, SNACKS, PROTEIN, DAIRY, etc.
    private String brand;

    @Column(name = "serving_size")
    private String servingSize; // e.g., "100g", "1 cup", "1 piece"

    @Column(name = "serving_unit")
    private String servingUnit; // g, ml, piece

    @Column(name = "serving_amount")
    private Double servingAmount; // numeric serving size

    private Double calories;
    private Double protein; // grams
    private Double carbs; // grams
    private Double fat; // grams
    private Double fiber; // grams
    private Double sugar; // grams
    private Double sodium; // mg

    private String source; // SYSTEM, USER

    @Column(name = "created_by")
    private Long createdBy; // userId if source=USER

    @Column(name = "is_verified")
    private Boolean isVerified;
}

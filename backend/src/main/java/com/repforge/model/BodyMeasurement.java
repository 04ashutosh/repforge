package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "body_measurements")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BodyMeasurement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "measurement_date")
    private LocalDate date;

    private Double weight;

    @Column(name = "body_fat_percentage")
    private Double bodyFatPercentage;

    private Double chest;
    private Double waist;
    private Double hips;
    private Double arms;
    private Double thighs;

    private String notes;
}

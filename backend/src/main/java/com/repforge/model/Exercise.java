package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exercises")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category; // CHEST, BACK, BICEPS, TRICEPS, SHOULDERS, LEGS, ABS, CARDIO

    @Column(name = "exercise_type")
    private String exerciseType; // WEIGHT_REPS, BODYWEIGHT, TIME, DISTANCE

    private String notes;

    @Column(name = "weight_unit")
    private String weightUnit; // KG, LB

    @Column(name = "is_custom")
    private Boolean isCustom;

    @Column(name = "created_by")
    private Long createdBy; // userId if custom
}

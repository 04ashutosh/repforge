package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "personal_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PersonalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "exercise_id", nullable = false)
    private Long exerciseId;

    @Column(name = "pr_type")
    private String prType; // MAX_WEIGHT, MAX_REPS, MAX_VOLUME, MAX_1RM

    @Column(name = "pr_value")
    private Double value;

    private Double weight;
    private Integer reps;

    @Column(name = "pr_date")
    private LocalDate date;
}

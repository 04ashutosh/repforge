package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private Double height; // cm
    private Double weight; // kg
    private Integer age;
    private String gender; // MALE, FEMALE, OTHER

    @Column(name = "fitness_goal")
    private String fitnessGoal; // BULK, CUT, MAINTAIN

    @Column(name = "daily_calorie_target")
    private Integer dailyCalorieTarget;

    @Column(name = "protein_goal")
    private Integer proteinGoal;

    @Column(name = "carbs_goal")
    private Integer carbsGoal;

    @Column(name = "fat_goal")
    private Integer fatGoal;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

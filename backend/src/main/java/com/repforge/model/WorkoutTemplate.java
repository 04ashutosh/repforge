package com.repforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "workout_templates")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class WorkoutTemplate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String name;        // e.g., "Push Day", "Pull Day"

    @Column(columnDefinition = "TEXT")
    private String exerciseIds; // comma-separated exercise IDs

    private String description;
}

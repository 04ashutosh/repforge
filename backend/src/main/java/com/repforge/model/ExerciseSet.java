package com.repforge.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exercise_sets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExerciseSet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_exercise_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private WorkoutExercise workoutExercise;

    @Column(name = "set_number")
    private Integer setNumber;

    private Double weight;
    private Integer reps;
    private Boolean completed;

    @Column(name = "is_pr")
    private Boolean isPr;
}

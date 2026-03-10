package com.repforge.repository;

import com.repforge.model.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Long> {
    @Query("SELECT we FROM WorkoutExercise we JOIN we.workout w WHERE w.userId = :userId AND we.exercise.id = :exerciseId ORDER BY w.date DESC")
    List<WorkoutExercise> findByUserAndExercise(Long userId, Long exerciseId);

    @Query("SELECT DISTINCT we.exercise.category FROM WorkoutExercise we JOIN we.workout w WHERE w.userId = :userId AND w.date BETWEEN :start AND :end")
    List<String> findMuscleGroupsTrainedBetween(Long userId, LocalDate start, LocalDate end);
}

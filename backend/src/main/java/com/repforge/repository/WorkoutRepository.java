package com.repforge.repository;

import com.repforge.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByUserIdOrderByDateDesc(Long userId);

    List<Workout> findByUserIdAndDate(Long userId, LocalDate date);

    List<Workout> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);

    Optional<Workout> findByIdAndUserId(Long id, Long userId);

    @Query("SELECT COUNT(w) FROM Workout w WHERE w.userId = :userId")
    Integer countByUserId(Long userId);

    @Query("SELECT w.date FROM Workout w WHERE w.userId = :userId AND w.date BETWEEN :start AND :end")
    List<LocalDate> findWorkoutDatesBetween(Long userId, LocalDate start, LocalDate end);
}

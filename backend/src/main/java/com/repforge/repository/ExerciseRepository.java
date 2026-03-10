package com.repforge.repository;

import com.repforge.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    List<Exercise> findByCategory(String category);

    @Query("SELECT e FROM Exercise e WHERE (e.isCustom = false OR e.createdBy = :userId) AND LOWER(e.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Exercise> searchExercises(String query, Long userId);

    @Query("SELECT e FROM Exercise e WHERE e.isCustom = false OR e.createdBy = :userId")
    List<Exercise> findAllForUser(Long userId);

    @Query("SELECT DISTINCT e.category FROM Exercise e WHERE e.isCustom = false")
    List<String> findAllCategories();
}

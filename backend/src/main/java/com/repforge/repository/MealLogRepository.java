package com.repforge.repository;

import com.repforge.model.MealLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface MealLogRepository extends JpaRepository<MealLog, Long> {
    List<MealLog> findByUserIdAndDate(Long userId, LocalDate date);

    List<MealLog> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);

    List<MealLog> findByUserIdAndDateAndMealType(Long userId, LocalDate date, String mealType);
}

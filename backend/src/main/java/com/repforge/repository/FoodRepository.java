package com.repforge.repository;

import com.repforge.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {
    @Query("SELECT f FROM Food f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :query, '%')) AND (f.source = 'SYSTEM' OR f.createdBy = :userId)")
    List<Food> searchFoods(String query, Long userId);

    List<Food> findByCategory(String category);

    @Query("SELECT f FROM Food f WHERE f.source = 'SYSTEM' OR f.createdBy = :userId")
    List<Food> findAllForUser(Long userId);

    @Query("SELECT DISTINCT f.category FROM Food f WHERE f.source = 'SYSTEM'")
    List<String> findAllCategories();

    List<Food> findByCreatedBy(Long userId);
}

package com.repforge.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

public class NutritionDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LogMealRequest {
        private LocalDate date;
        private String mealType;
        private List<MealItemRequest> items;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MealItemRequest {
        private Long foodId;
        private Double servingQuantity;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateFoodRequest {
        private String name;
        private String category;
        private String brand;
        private String servingSize;
        private String servingUnit;
        private Double servingAmount;
        private Double calories;
        private Double protein;
        private Double carbs;
        private Double fat;
        private Double fiber;
        private Double sugar;
        private Double sodium;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DailySummary {
        private LocalDate date;
        private Double totalCalories;
        private Double totalProtein;
        private Double totalCarbs;
        private Double totalFat;
        private Integer calorieGoal;
        private Integer proteinGoal;
        private Integer carbsGoal;
        private Integer fatGoal;
        private List<MealSummary> meals;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MealSummary {
        private Long id;
        private String mealType;
        private Double calories;
        private Double protein;
        private Double carbs;
        private Double fat;
        private List<MealItemResponse> items;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MealItemResponse {
        private Long id;
        private Long foodId;
        private String foodName;
        private Double servingQuantity;
        private String servingSize;
        private Double calories;
        private Double protein;
        private Double carbs;
        private Double fat;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FoodAnalysisResponse {
        private String food;
        private Double calories;
        private Double protein;
        private Double carbs;
        private Double fat;
        private String serving;
        private boolean success;
        private String message;
    }
}

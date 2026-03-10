package com.repforge.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class AnalyticsDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DashboardStats {
        private Integer totalWorkouts;
        private Integer currentStreak;
        private Integer longestStreak;
        private Double totalWeightLifted;
        private Integer exercisesLogged;
        private Integer prsThisMonth;
        private Double todayCalories;
        private Integer calorieGoal;
        private Double todayProtein;
        private Integer proteinGoal;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StrengthProgress {
        private Long exerciseId;
        private String exerciseName;
        private List<StrengthDataPoint> dataPoints;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StrengthDataPoint {
        private LocalDate date;
        private Double maxWeight;
        private Integer maxReps;
        private Double estimated1RM;
        private Double totalVolume;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MuscleGroupStats {
        private String muscleGroup;
        private Integer workoutCount;
        private Double totalVolume;
        private LocalDate lastTrained;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WeeklyNutrition {
        private List<DailyNutritionPoint> dailyData;
        private Double avgCalories;
        private Double avgProtein;
        private Double avgCarbs;
        private Double avgFat;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DailyNutritionPoint {
        private LocalDate date;
        private Double calories;
        private Double protein;
        private Double carbs;
        private Double fat;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WorkoutRecommendation {
        private String muscleGroup;
        private Integer daysSinceLastTrained;
        private String message;
        private List<String> suggestedExercises;
    }
}

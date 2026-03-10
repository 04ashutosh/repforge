package com.repforge.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

public class WorkoutDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateWorkoutRequest {
        private LocalDate date;
        private String name;
        private String notes;
        private Integer duration;
        private List<WorkoutExerciseRequest> exercises;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkoutExerciseRequest {
        private Long exerciseId;
        private Integer orderIndex;
        private List<SetRequest> sets;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SetRequest {
        private Integer setNumber;
        private Double weight;
        private Integer reps;
        private Boolean completed;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WorkoutResponse {
        private Long id;
        private LocalDate date;
        private String name;
        private String notes;
        private Integer duration;
        private List<WorkoutExerciseResponse> exercises;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WorkoutExerciseResponse {
        private Long id;
        private Long exerciseId;
        private String exerciseName;
        private String category;
        private Integer orderIndex;
        private List<SetResponse> sets;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SetResponse {
        private Long id;
        private Integer setNumber;
        private Double weight;
        private Integer reps;
        private Boolean completed;
        private Boolean isPr;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CalendarDay {
        private LocalDate date;
        private List<String> muscleGroups;
        private int exerciseCount;
    }
}

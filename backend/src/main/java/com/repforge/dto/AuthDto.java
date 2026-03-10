package com.repforge.dto;

import lombok.*;

public class AuthDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RegisterRequest {
        private String name;
        private String email;
        private String password;
        private Double height;
        private Double weight;
        private Integer age;
        private String gender;
        private String fitnessGoal;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginRequest {
        private String email;
        private String password;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AuthResponse {
        private String token;
        private Long userId;
        private String name;
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UserProfile {
        private Long id;
        private String name;
        private String email;
        private Double height;
        private Double weight;
        private Integer age;
        private String gender;
        private String fitnessGoal;
        private Integer dailyCalorieTarget;
        private Integer proteinGoal;
        private Integer carbsGoal;
        private Integer fatGoal;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UpdateGoalsRequest {
        private Integer dailyCalorieTarget;
        private Integer proteinGoal;
        private Integer carbsGoal;
        private Integer fatGoal;
        private String fitnessGoal;
    }
}

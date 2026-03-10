package com.repforge.controller;

import com.repforge.model.BodyMeasurement;
import com.repforge.model.User;
import com.repforge.repository.BodyMeasurementRepository;
import com.repforge.repository.PersonalRecordRepository;
import com.repforge.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;
    private final PersonalRecordRepository prRepository;
    private final BodyMeasurementRepository bodyMeasurementRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(analyticsService.getDashboardStats(user.getId()));
    }

    @GetMapping("/strength/{exerciseId}")
    public ResponseEntity<?> getStrengthProgress(@AuthenticationPrincipal User user,
            @PathVariable Long exerciseId) {
        return ResponseEntity.ok(analyticsService.getStrengthProgress(user.getId(), exerciseId));
    }

    @GetMapping("/muscle-groups")
    public ResponseEntity<?> getMuscleGroups(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(analyticsService.getMuscleGroupStats(user.getId()));
    }

    @GetMapping("/weekly-nutrition")
    public ResponseEntity<?> getWeeklyNutrition(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(analyticsService.getWeeklyNutrition(user.getId()));
    }

    @GetMapping("/recommendations")
    public ResponseEntity<?> getRecommendations(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(analyticsService.getRecommendations(user.getId()));
    }

    @GetMapping("/prs")
    public ResponseEntity<?> getPersonalRecords(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(prRepository.findByUserId(user.getId()));
    }

    // Body Measurements
    @GetMapping("/body-measurements")
    public ResponseEntity<?> getBodyMeasurements(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(bodyMeasurementRepository.findByUserIdOrderByDateDesc(user.getId()));
    }

    @PostMapping("/body-measurements")
    public ResponseEntity<?> logBodyMeasurement(@AuthenticationPrincipal User user,
            @RequestBody BodyMeasurement measurement) {
        measurement.setUserId(user.getId());
        return ResponseEntity.ok(bodyMeasurementRepository.save(measurement));
    }
}

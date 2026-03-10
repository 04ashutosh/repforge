package com.repforge.controller;

import com.repforge.ai.GeminiVisionService;
import com.repforge.dto.NutritionDto;
import com.repforge.model.User;
import com.repforge.service.NutritionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class NutritionController {

    private final NutritionService nutritionService;
    private final GeminiVisionService geminiVisionService;

    // Food Database
    @GetMapping("/search")
    public ResponseEntity<?> searchFoods(@RequestParam String q,
            @AuthenticationPrincipal User user) {
        Long userId = user != null ? user.getId() : null;
        return ResponseEntity.ok(nutritionService.searchFoods(q, userId));
    }

    @GetMapping("/categories")
    public ResponseEntity<?> getCategories() {
        return ResponseEntity.ok(nutritionService.getFoodCategories());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(nutritionService.getFoodsByCategory(category));
    }

    @PostMapping("/custom")
    public ResponseEntity<?> createCustomFood(@AuthenticationPrincipal User user,
            @RequestBody NutritionDto.CreateFoodRequest request) {
        return ResponseEntity.ok(nutritionService.createCustomFood(user.getId(), request));
    }

    // AI Image Analysis
    @PostMapping("/analyze-image")
    public ResponseEntity<?> analyzeImage(@RequestParam("image") MultipartFile image) {
        try {
            byte[] imageBytes = image.getBytes();
            String mimeType = image.getContentType() != null ? image.getContentType() : "image/jpeg";
            NutritionDto.FoodAnalysisResponse result = geminiVisionService.analyzeImage(imageBytes, mimeType);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to analyze image: " + e.getMessage()));
        }
    }

    // Meal Logging
    @PostMapping("/meals")
    public ResponseEntity<?> logMeal(@AuthenticationPrincipal User user,
            @RequestBody NutritionDto.LogMealRequest request) {
        nutritionService.logMeal(user.getId(), request);
        return ResponseEntity.ok(Map.of("message", "Meal logged"));
    }

    @GetMapping("/daily")
    public ResponseEntity<?> getDailySummary(@AuthenticationPrincipal User user,
            @RequestParam(required = false) String date) {
        LocalDate d = date != null ? LocalDate.parse(date) : LocalDate.now();
        return ResponseEntity.ok(nutritionService.getDailySummary(user.getId(), d));
    }

    @DeleteMapping("/meals/{id}")
    public ResponseEntity<?> deleteMealLog(@AuthenticationPrincipal User user,
            @PathVariable Long id) {
        nutritionService.deleteMealLog(user.getId(), id);
        return ResponseEntity.ok(Map.of("message", "Meal deleted"));
    }
}

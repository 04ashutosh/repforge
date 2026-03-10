package com.repforge.controller;

import com.repforge.model.Exercise;
import com.repforge.model.User;
import com.repforge.repository.ExerciseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseRepository exerciseRepository;

    @GetMapping
    public ResponseEntity<?> getAllExercises(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(exerciseRepository.findAllForUser(user.getId()));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllPublicExercises() {
        return ResponseEntity.ok(exerciseRepository.findAll().stream()
                .filter(e -> !Boolean.TRUE.equals(e.getIsCustom())).toList());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchExercises(@RequestParam String q,
            @AuthenticationPrincipal User user) {
        Long userId = user != null ? user.getId() : 0L;
        return ResponseEntity.ok(exerciseRepository.searchExercises(q, userId));
    }

    @GetMapping("/categories")
    public ResponseEntity<?> getCategories() {
        return ResponseEntity.ok(exerciseRepository.findAllCategories());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(exerciseRepository.findByCategory(category));
    }

    @PostMapping("/custom")
    public ResponseEntity<?> createCustomExercise(@AuthenticationPrincipal User user,
            @RequestBody Exercise exercise) {
        exercise.setIsCustom(true);
        exercise.setCreatedBy(user.getId());
        return ResponseEntity.ok(exerciseRepository.save(exercise));
    }
}

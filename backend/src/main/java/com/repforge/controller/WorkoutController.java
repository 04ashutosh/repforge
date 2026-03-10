package com.repforge.controller;

import com.repforge.dto.WorkoutDto;
import com.repforge.model.User;
import com.repforge.model.WorkoutTemplate;
import com.repforge.repository.WorkoutTemplateRepository;
import com.repforge.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;
    private final WorkoutTemplateRepository templateRepository;

    @PostMapping
    public ResponseEntity<?> createWorkout(@AuthenticationPrincipal User user,
            @RequestBody WorkoutDto.CreateWorkoutRequest request) {
        return ResponseEntity.ok(workoutService.createWorkout(user.getId(), request));
    }

    @GetMapping("/history")
    public ResponseEntity<?> getHistory(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(workoutService.getHistory(user.getId()));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<?> getByDate(@AuthenticationPrincipal User user,
            @PathVariable String date) {
        return ResponseEntity.ok(workoutService.getByDate(user.getId(), LocalDate.parse(date)));
    }

    @GetMapping("/calendar")
    public ResponseEntity<?> getCalendar(@AuthenticationPrincipal User user,
            @RequestParam int year, @RequestParam int month) {
        return ResponseEntity.ok(workoutService.getCalendar(user.getId(), year, month));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWorkout(@AuthenticationPrincipal User user,
            @PathVariable Long id) {
        workoutService.deleteWorkout(user.getId(), id);
        return ResponseEntity.ok(Map.of("message", "Workout deleted"));
    }

    // Templates
    @GetMapping("/templates")
    public ResponseEntity<?> getTemplates(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(templateRepository.findByUserId(user.getId()));
    }

    @PostMapping("/templates")
    public ResponseEntity<?> createTemplate(@AuthenticationPrincipal User user,
            @RequestBody WorkoutTemplate template) {
        template.setUserId(user.getId());
        return ResponseEntity.ok(templateRepository.save(template));
    }

    @DeleteMapping("/templates/{id}")
    public ResponseEntity<?> deleteTemplate(@PathVariable Long id) {
        templateRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Template deleted"));
    }
}

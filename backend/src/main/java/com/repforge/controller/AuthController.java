package com.repforge.controller;

import com.repforge.dto.AuthDto;
import com.repforge.model.User;
import com.repforge.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthDto.RegisterRequest request) {
        try {
            return ResponseEntity.ok(authService.register(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDto.LoginRequest request) {
        try {
            return ResponseEntity.ok(authService.login(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(authService.getProfile(user.getId()));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal User user,
            @RequestBody AuthDto.UserProfile profile) {
        return ResponseEntity.ok(authService.updateProfile(user.getId(), profile));
    }

    @PutMapping("/goals")
    public ResponseEntity<?> updateGoals(@AuthenticationPrincipal User user,
            @RequestBody AuthDto.UpdateGoalsRequest goals) {
        authService.updateGoals(user.getId(), goals);
        return ResponseEntity.ok(java.util.Map.of("message", "Goals updated"));
    }
}

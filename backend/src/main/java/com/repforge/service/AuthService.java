package com.repforge.service;

import com.repforge.dto.AuthDto;
import com.repforge.model.User;
import com.repforge.model.UserStreak;
import com.repforge.repository.UserRepository;
import com.repforge.repository.UserStreakRepository;
import com.repforge.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserStreakRepository userStreakRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthDto.AuthResponse register(AuthDto.RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .height(request.getHeight())
                .weight(request.getWeight())
                .age(request.getAge())
                .gender(request.getGender())
                .fitnessGoal(request.getFitnessGoal())
                .dailyCalorieTarget(2200)
                .proteinGoal(160)
                .carbsGoal(200)
                .fatGoal(70)
                .build();

        user = userRepository.save(user);

        // Initialize streak
        userStreakRepository.save(UserStreak.builder()
                .userId(user.getId())
                .currentStreak(0).longestStreak(0).totalWorkouts(0)
                .build());

        String token = jwtUtils.generateToken(user.getEmail(), user.getId());
        return AuthDto.AuthResponse.builder()
                .token(token).userId(user.getId()).name(user.getName()).email(user.getEmail())
                .build();
    }

    public AuthDto.AuthResponse login(AuthDto.LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtils.generateToken(user.getEmail(), user.getId());
        return AuthDto.AuthResponse.builder()
                .token(token).userId(user.getId()).name(user.getName()).email(user.getEmail())
                .build();
    }

    public AuthDto.UserProfile getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return AuthDto.UserProfile.builder()
                .id(user.getId()).name(user.getName()).email(user.getEmail())
                .height(user.getHeight()).weight(user.getWeight()).age(user.getAge())
                .gender(user.getGender()).fitnessGoal(user.getFitnessGoal())
                .dailyCalorieTarget(user.getDailyCalorieTarget())
                .proteinGoal(user.getProteinGoal()).carbsGoal(user.getCarbsGoal()).fatGoal(user.getFatGoal())
                .build();
    }

    public AuthDto.UserProfile updateProfile(Long userId, AuthDto.UserProfile profile) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        if (profile.getName() != null)
            user.setName(profile.getName());
        if (profile.getHeight() != null)
            user.setHeight(profile.getHeight());
        if (profile.getWeight() != null)
            user.setWeight(profile.getWeight());
        if (profile.getAge() != null)
            user.setAge(profile.getAge());
        if (profile.getGender() != null)
            user.setGender(profile.getGender());
        if (profile.getFitnessGoal() != null)
            user.setFitnessGoal(profile.getFitnessGoal());
        userRepository.save(user);
        return getProfile(userId);
    }

    public void updateGoals(Long userId, AuthDto.UpdateGoalsRequest goals) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        if (goals.getDailyCalorieTarget() != null)
            user.setDailyCalorieTarget(goals.getDailyCalorieTarget());
        if (goals.getProteinGoal() != null)
            user.setProteinGoal(goals.getProteinGoal());
        if (goals.getCarbsGoal() != null)
            user.setCarbsGoal(goals.getCarbsGoal());
        if (goals.getFatGoal() != null)
            user.setFatGoal(goals.getFatGoal());
        if (goals.getFitnessGoal() != null)
            user.setFitnessGoal(goals.getFitnessGoal());
        userRepository.save(user);
    }
}

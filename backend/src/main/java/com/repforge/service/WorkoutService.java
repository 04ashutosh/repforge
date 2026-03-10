package com.repforge.service;

import com.repforge.dto.WorkoutDto;
import com.repforge.model.*;
import com.repforge.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;
    private final PersonalRecordRepository prRepository;
    private final UserStreakRepository streakRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;

    @Transactional
    public WorkoutDto.WorkoutResponse createWorkout(Long userId, WorkoutDto.CreateWorkoutRequest request) {
        Workout workout = Workout.builder()
                .userId(userId)
                .date(request.getDate() != null ? request.getDate() : LocalDate.now())
                .name(request.getName())
                .notes(request.getNotes())
                .duration(request.getDuration())
                .build();

        if (request.getExercises() != null) {
            for (WorkoutDto.WorkoutExerciseRequest exReq : request.getExercises()) {
                Exercise exercise = exerciseRepository.findById(exReq.getExerciseId())
                        .orElseThrow(() -> new RuntimeException("Exercise not found: " + exReq.getExerciseId()));

                WorkoutExercise we = WorkoutExercise.builder()
                        .workout(workout)
                        .exercise(exercise)
                        .orderIndex(exReq.getOrderIndex())
                        .build();

                if (exReq.getSets() != null) {
                    for (WorkoutDto.SetRequest setReq : exReq.getSets()) {
                        ExerciseSet set = ExerciseSet.builder()
                                .workoutExercise(we)
                                .setNumber(setReq.getSetNumber())
                                .weight(setReq.getWeight())
                                .reps(setReq.getReps())
                                .completed(setReq.getCompleted() != null ? setReq.getCompleted() : true)
                                .isPr(false)
                                .build();
                        we.getSets().add(set);
                    }
                }
                workout.getExercises().add(we);
            }
        }

        workout = workoutRepository.save(workout);

        // Check for PRs
        detectPersonalRecords(userId, workout);
        // Update streak
        updateStreak(userId, workout.getDate());

        return mapToResponse(workout);
    }

    public List<WorkoutDto.WorkoutResponse> getHistory(Long userId) {
        return workoutRepository.findByUserIdOrderByDateDesc(userId).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<WorkoutDto.WorkoutResponse> getByDate(Long userId, LocalDate date) {
        return workoutRepository.findByUserIdAndDate(userId, date).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<WorkoutDto.CalendarDay> getCalendar(Long userId, int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Workout> workouts = workoutRepository.findByUserIdAndDateBetween(userId, start, end);
        Map<LocalDate, List<Workout>> byDate = workouts.stream().collect(Collectors.groupingBy(Workout::getDate));

        return byDate.entrySet().stream().map(entry -> {
            List<String> muscleGroups = entry.getValue().stream()
                    .flatMap(w -> w.getExercises().stream())
                    .map(we -> we.getExercise().getCategory())
                    .distinct()
                    .collect(Collectors.toList());
            return WorkoutDto.CalendarDay.builder()
                    .date(entry.getKey())
                    .muscleGroups(muscleGroups)
                    .exerciseCount(entry.getValue().stream().mapToInt(w -> w.getExercises().size()).sum())
                    .build();
        }).sorted(Comparator.comparing(WorkoutDto.CalendarDay::getDate)).collect(Collectors.toList());
    }

    @Transactional
    public void deleteWorkout(Long userId, Long workoutId) {
        Workout workout = workoutRepository.findByIdAndUserId(workoutId, userId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));
        workoutRepository.delete(workout);
    }

    private void detectPersonalRecords(Long userId, Workout workout) {
        for (WorkoutExercise we : workout.getExercises()) {
            for (ExerciseSet set : we.getSets()) {
                if (set.getWeight() != null && set.getReps() != null) {
                    // Check max weight PR
                    Optional<PersonalRecord> existingPr = prRepository
                            .findByUserIdAndExerciseIdAndPrType(userId, we.getExercise().getId(), "MAX_WEIGHT");
                    if (existingPr.isEmpty() || existingPr.get().getValue() < set.getWeight()) {
                        PersonalRecord pr = existingPr.orElse(PersonalRecord.builder()
                                .userId(userId).exerciseId(we.getExercise().getId()).prType("MAX_WEIGHT").build());
                        pr.setValue(set.getWeight());
                        pr.setWeight(set.getWeight());
                        pr.setReps(set.getReps());
                        pr.setDate(workout.getDate());
                        prRepository.save(pr);
                        set.setIsPr(true);
                    }

                    // Check estimated 1RM PR
                    double estimated1RM = set.getWeight() * (1 + set.getReps() / 30.0);
                    Optional<PersonalRecord> existing1rm = prRepository
                            .findByUserIdAndExerciseIdAndPrType(userId, we.getExercise().getId(), "MAX_1RM");
                    if (existing1rm.isEmpty() || existing1rm.get().getValue() < estimated1RM) {
                        PersonalRecord pr = existing1rm.orElse(PersonalRecord.builder()
                                .userId(userId).exerciseId(we.getExercise().getId()).prType("MAX_1RM").build());
                        pr.setValue(estimated1RM);
                        pr.setWeight(set.getWeight());
                        pr.setReps(set.getReps());
                        pr.setDate(workout.getDate());
                        prRepository.save(pr);
                    }
                }
            }
        }
    }

    private void updateStreak(Long userId, LocalDate workoutDate) {
        UserStreak streak = streakRepository.findByUserId(userId)
                .orElse(UserStreak.builder().userId(userId).currentStreak(0).longestStreak(0).totalWorkouts(0).build());

        streak.setTotalWorkouts(streak.getTotalWorkouts() + 1);

        if (streak.getLastWorkoutDate() == null) {
            streak.setCurrentStreak(1);
        } else if (workoutDate.equals(streak.getLastWorkoutDate().plusDays(1))) {
            streak.setCurrentStreak(streak.getCurrentStreak() + 1);
        } else if (!workoutDate.equals(streak.getLastWorkoutDate())) {
            streak.setCurrentStreak(1);
        }

        if (streak.getCurrentStreak() > streak.getLongestStreak()) {
            streak.setLongestStreak(streak.getCurrentStreak());
        }
        streak.setLastWorkoutDate(workoutDate);
        streakRepository.save(streak);
    }

    private WorkoutDto.WorkoutResponse mapToResponse(Workout workout) {
        return WorkoutDto.WorkoutResponse.builder()
                .id(workout.getId()).date(workout.getDate()).name(workout.getName())
                .notes(workout.getNotes()).duration(workout.getDuration())
                .exercises(workout.getExercises().stream().map(we -> WorkoutDto.WorkoutExerciseResponse.builder()
                        .id(we.getId())
                        .exerciseId(we.getExercise().getId())
                        .exerciseName(we.getExercise().getName())
                        .category(we.getExercise().getCategory())
                        .orderIndex(we.getOrderIndex())
                        .sets(we.getSets().stream().map(s -> WorkoutDto.SetResponse.builder()
                                .id(s.getId()).setNumber(s.getSetNumber())
                                .weight(s.getWeight()).reps(s.getReps())
                                .completed(s.getCompleted()).isPr(s.getIsPr())
                                .build()).collect(Collectors.toList()))
                        .build()).collect(Collectors.toList()))
                .build();
    }
}

package com.repforge.service;

import com.repforge.dto.AnalyticsDto;
import com.repforge.model.*;
import com.repforge.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final WorkoutRepository workoutRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;
    private final PersonalRecordRepository prRepository;
    private final UserStreakRepository streakRepository;
    private final MealLogRepository mealLogRepository;
    private final UserRepository userRepository;
    private final ExerciseRepository exerciseRepository;

    public AnalyticsDto.DashboardStats getDashboardStats(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        UserStreak streak = streakRepository.findByUserId(userId)
                .orElse(UserStreak.builder().currentStreak(0).longestStreak(0).totalWorkouts(0).build());

        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.withDayOfMonth(1);

        // Count PRs this month
        int prsThisMonth = prRepository.findByUserIdAndDateAfter(userId, monthStart).size();

        // Today's nutrition
        List<MealLog> todayMeals = mealLogRepository.findByUserIdAndDate(userId, today);
        double todayCal = 0, todayPro = 0;
        for (MealLog meal : todayMeals) {
            for (MealLogItem item : meal.getItems()) {
                todayCal += item.getCalories();
                todayPro += item.getProtein();
            }
        }

        // Total weight lifted (last 30 days)
        List<Workout> recentWorkouts = workoutRepository.findByUserIdAndDateBetween(userId, today.minusDays(30), today);
        double totalWeight = 0;
        int totalExercises = 0;
        for (Workout w : recentWorkouts) {
            for (WorkoutExercise we : w.getExercises()) {
                totalExercises++;
                for (ExerciseSet s : we.getSets()) {
                    if (s.getWeight() != null && s.getReps() != null) {
                        totalWeight += s.getWeight() * s.getReps();
                    }
                }
            }
        }

        return AnalyticsDto.DashboardStats.builder()
                .totalWorkouts(streak.getTotalWorkouts())
                .currentStreak(streak.getCurrentStreak())
                .longestStreak(streak.getLongestStreak())
                .totalWeightLifted(totalWeight)
                .exercisesLogged(totalExercises)
                .prsThisMonth(prsThisMonth)
                .todayCalories(todayCal)
                .calorieGoal(user.getDailyCalorieTarget())
                .todayProtein(todayPro)
                .proteinGoal(user.getProteinGoal())
                .build();
    }

    public AnalyticsDto.StrengthProgress getStrengthProgress(Long userId, Long exerciseId) {
        Exercise exercise = exerciseRepository.findById(exerciseId).orElseThrow();
        List<WorkoutExercise> history = workoutExerciseRepository.findByUserAndExercise(userId, exerciseId);

        List<AnalyticsDto.StrengthDataPoint> dataPoints = history.stream().map(we -> {
            double maxW = 0, totalVol = 0, max1RM = 0;
            int maxR = 0;
            for (ExerciseSet s : we.getSets()) {
                if (s.getWeight() != null) {
                    if (s.getWeight() > maxW)
                        maxW = s.getWeight();
                    if (s.getReps() != null) {
                        if (s.getReps() > maxR)
                            maxR = s.getReps();
                        totalVol += s.getWeight() * s.getReps();
                        double est = s.getWeight() * (1 + s.getReps() / 30.0);
                        if (est > max1RM)
                            max1RM = est;
                    }
                }
            }
            return AnalyticsDto.StrengthDataPoint.builder()
                    .date(we.getWorkout().getDate())
                    .maxWeight(maxW).maxReps(maxR)
                    .estimated1RM(max1RM).totalVolume(totalVol)
                    .build();
        }).sorted(Comparator.comparing(AnalyticsDto.StrengthDataPoint::getDate))
                .collect(Collectors.toList());

        return AnalyticsDto.StrengthProgress.builder()
                .exerciseId(exerciseId).exerciseName(exercise.getName())
                .dataPoints(dataPoints).build();
    }

    public List<AnalyticsDto.MuscleGroupStats> getMuscleGroupStats(Long userId) {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(30);
        List<Workout> workouts = workoutRepository.findByUserIdAndDateBetween(userId, start, end);

        Map<String, List<WorkoutExercise>> byGroup = new HashMap<>();
        for (Workout w : workouts) {
            for (WorkoutExercise we : w.getExercises()) {
                byGroup.computeIfAbsent(we.getExercise().getCategory(), k -> new ArrayList<>()).add(we);
            }
        }

        return byGroup.entrySet().stream().map(entry -> {
            double totalVol = 0;
            LocalDate last = null;
            for (WorkoutExercise we : entry.getValue()) {
                LocalDate d = we.getWorkout().getDate();
                if (last == null || d.isAfter(last))
                    last = d;
                for (ExerciseSet s : we.getSets()) {
                    if (s.getWeight() != null && s.getReps() != null)
                        totalVol += s.getWeight() * s.getReps();
                }
            }
            return AnalyticsDto.MuscleGroupStats.builder()
                    .muscleGroup(entry.getKey()).workoutCount(entry.getValue().size())
                    .totalVolume(totalVol).lastTrained(last).build();
        }).collect(Collectors.toList());
    }

    public AnalyticsDto.WeeklyNutrition getWeeklyNutrition(Long userId) {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        List<MealLog> meals = mealLogRepository.findByUserIdAndDateBetween(userId, start, end);

        Map<LocalDate, double[]> byDate = new LinkedHashMap<>();
        for (int i = 0; i < 7; i++)
            byDate.put(start.plusDays(i), new double[4]);

        for (MealLog meal : meals) {
            double[] totals = byDate.computeIfAbsent(meal.getDate(), k -> new double[4]);
            for (MealLogItem item : meal.getItems()) {
                totals[0] += item.getCalories();
                totals[1] += item.getProtein();
                totals[2] += item.getCarbs();
                totals[3] += item.getFat();
            }
        }

        List<AnalyticsDto.DailyNutritionPoint> daily = byDate.entrySet().stream()
                .map(e -> AnalyticsDto.DailyNutritionPoint.builder()
                        .date(e.getKey()).calories(e.getValue()[0]).protein(e.getValue()[1])
                        .carbs(e.getValue()[2]).fat(e.getValue()[3]).build())
                .collect(Collectors.toList());

        double avgCal = daily.stream().mapToDouble(AnalyticsDto.DailyNutritionPoint::getCalories).average().orElse(0);
        double avgPro = daily.stream().mapToDouble(AnalyticsDto.DailyNutritionPoint::getProtein).average().orElse(0);
        double avgCarb = daily.stream().mapToDouble(AnalyticsDto.DailyNutritionPoint::getCarbs).average().orElse(0);
        double avgFat = daily.stream().mapToDouble(AnalyticsDto.DailyNutritionPoint::getFat).average().orElse(0);

        return AnalyticsDto.WeeklyNutrition.builder()
                .dailyData(daily).avgCalories(avgCal).avgProtein(avgPro).avgCarbs(avgCarb).avgFat(avgFat)
                .build();
    }

    public List<AnalyticsDto.WorkoutRecommendation> getRecommendations(Long userId) {
        List<AnalyticsDto.MuscleGroupStats> stats = getMuscleGroupStats(userId);
        List<String> allGroups = List.of("CHEST", "BACK", "BICEPS", "TRICEPS", "SHOULDERS", "LEGS", "ABS");
        List<AnalyticsDto.WorkoutRecommendation> recs = new ArrayList<>();

        Map<String, LocalDate> lastTrained = stats.stream()
                .collect(Collectors.toMap(AnalyticsDto.MuscleGroupStats::getMuscleGroup,
                        AnalyticsDto.MuscleGroupStats::getLastTrained));

        for (String group : allGroups) {
            LocalDate last = lastTrained.get(group);
            int daysSince = last != null ? (int) (LocalDate.now().toEpochDay() - last.toEpochDay()) : 30;
            if (daysSince >= 5) {
                List<Exercise> exercises = exerciseRepository.findByCategory(group);
                List<String> names = exercises.stream().limit(3).map(Exercise::getName).collect(Collectors.toList());
                recs.add(AnalyticsDto.WorkoutRecommendation.builder()
                        .muscleGroup(group).daysSinceLastTrained(daysSince)
                        .message(String.format("You haven't trained %s in %d days!", group.toLowerCase(), daysSince))
                        .suggestedExercises(names).build());
            }
        }

        recs.sort(Comparator.comparingInt(AnalyticsDto.WorkoutRecommendation::getDaysSinceLastTrained).reversed());
        return recs;
    }
}

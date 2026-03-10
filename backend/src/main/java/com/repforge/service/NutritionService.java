package com.repforge.service;

import com.repforge.dto.NutritionDto;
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
public class NutritionService {

    private final FoodRepository foodRepository;
    private final MealLogRepository mealLogRepository;
    private final UserRepository userRepository;

    public List<Food> searchFoods(String query, Long userId) {
        return foodRepository.searchFoods(query, userId != null ? userId : 0L);
    }

    public List<String> getFoodCategories() {
        return foodRepository.findAllCategories();
    }

    public List<Food> getFoodsByCategory(String category) {
        return foodRepository.findByCategory(category);
    }

    public Food createCustomFood(Long userId, NutritionDto.CreateFoodRequest request) {
        Food food = Food.builder()
                .name(request.getName())
                .category(request.getCategory() != null ? request.getCategory() : "CUSTOM")
                .brand(request.getBrand())
                .servingSize(request.getServingSize())
                .servingUnit(request.getServingUnit())
                .servingAmount(request.getServingAmount())
                .calories(request.getCalories())
                .protein(request.getProtein())
                .carbs(request.getCarbs())
                .fat(request.getFat())
                .fiber(request.getFiber())
                .sugar(request.getSugar())
                .sodium(request.getSodium())
                .source("USER")
                .createdBy(userId)
                .isVerified(false)
                .build();
        return foodRepository.save(food);
    }

    @Transactional
    public void logMeal(Long userId, NutritionDto.LogMealRequest request) {
        MealLog mealLog = MealLog.builder()
                .userId(userId)
                .date(request.getDate() != null ? request.getDate() : LocalDate.now())
                .mealType(request.getMealType())
                .build();

        if (request.getItems() != null) {
            for (NutritionDto.MealItemRequest itemReq : request.getItems()) {
                Food food = foodRepository.findById(itemReq.getFoodId())
                        .orElseThrow(() -> new RuntimeException("Food not found: " + itemReq.getFoodId()));

                double qty = itemReq.getServingQuantity() != null ? itemReq.getServingQuantity() : 1.0;
                MealLogItem item = MealLogItem.builder()
                        .mealLog(mealLog)
                        .food(food)
                        .servingQuantity(qty)
                        .calories(food.getCalories() * qty)
                        .protein(food.getProtein() * qty)
                        .carbs(food.getCarbs() * qty)
                        .fat(food.getFat() * qty)
                        .build();
                mealLog.getItems().add(item);
            }
        }
        mealLogRepository.save(mealLog);
    }

    public NutritionDto.DailySummary getDailySummary(Long userId, LocalDate date) {
        User user = userRepository.findById(userId).orElseThrow();
        List<MealLog> meals = mealLogRepository.findByUserIdAndDate(userId, date);

        double totalCal = 0, totalPro = 0, totalCarb = 0, totalFat = 0;
        List<NutritionDto.MealSummary> mealSummaries = new ArrayList<>();

        for (MealLog meal : meals) {
            double mealCal = 0, mealPro = 0, mealCarb = 0, mealFat = 0;
            List<NutritionDto.MealItemResponse> items = new ArrayList<>();

            for (MealLogItem item : meal.getItems()) {
                mealCal += item.getCalories();
                mealPro += item.getProtein();
                mealCarb += item.getCarbs();
                mealFat += item.getFat();
                items.add(NutritionDto.MealItemResponse.builder()
                        .id(item.getId()).foodId(item.getFood().getId())
                        .foodName(item.getFood().getName())
                        .servingQuantity(item.getServingQuantity())
                        .servingSize(item.getFood().getServingSize())
                        .calories(item.getCalories()).protein(item.getProtein())
                        .carbs(item.getCarbs()).fat(item.getFat())
                        .build());
            }

            totalCal += mealCal;
            totalPro += mealPro;
            totalCarb += mealCarb;
            totalFat += mealFat;
            mealSummaries.add(NutritionDto.MealSummary.builder()
                    .id(meal.getId()).mealType(meal.getMealType())
                    .calories(mealCal).protein(mealPro).carbs(mealCarb).fat(mealFat)
                    .items(items).build());
        }

        return NutritionDto.DailySummary.builder()
                .date(date).totalCalories(totalCal).totalProtein(totalPro)
                .totalCarbs(totalCarb).totalFat(totalFat)
                .calorieGoal(user.getDailyCalorieTarget()).proteinGoal(user.getProteinGoal())
                .carbsGoal(user.getCarbsGoal()).fatGoal(user.getFatGoal())
                .meals(mealSummaries).build();
    }

    public void deleteMealLog(Long userId, Long mealLogId) {
        MealLog log = mealLogRepository.findById(mealLogId).orElseThrow();
        if (!log.getUserId().equals(userId))
            throw new RuntimeException("Unauthorized");
        mealLogRepository.delete(log);
    }
}

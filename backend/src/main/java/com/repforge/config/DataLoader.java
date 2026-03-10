package com.repforge.config;

import com.repforge.model.Exercise;
import com.repforge.model.Food;
import com.repforge.repository.ExerciseRepository;
import com.repforge.repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final ExerciseRepository exerciseRepository;
    private final FoodRepository foodRepository;

    @Override
    public void run(String... args) {
        if (exerciseRepository.count() == 0) {
            loadExercises();
            log.info("Loaded {} exercises", exerciseRepository.count());
        }
        if (foodRepository.count() == 0) {
            loadFoods();
            log.info("Loaded {} foods", foodRepository.count());
        }
    }

    private void loadExercises() {
        // CHEST
        ex("Barbell Bench Press", "CHEST", "WEIGHT_REPS");
        ex("Incline Barbell Bench Press", "CHEST", "WEIGHT_REPS");
        ex("Decline Barbell Bench Press", "CHEST", "WEIGHT_REPS");
        ex("Dumbbell Bench Press", "CHEST", "WEIGHT_REPS");
        ex("Incline Dumbbell Press", "CHEST", "WEIGHT_REPS");
        ex("Decline Dumbbell Press", "CHEST", "WEIGHT_REPS");
        ex("Dumbbell Fly", "CHEST", "WEIGHT_REPS");
        ex("Incline Dumbbell Fly", "CHEST", "WEIGHT_REPS");
        ex("Cable Fly", "CHEST", "WEIGHT_REPS");
        ex("Cable Crossover", "CHEST", "WEIGHT_REPS");
        ex("Pec Deck", "CHEST", "WEIGHT_REPS");
        ex("Machine Chest Press", "CHEST", "WEIGHT_REPS");
        ex("Push Up", "CHEST", "BODYWEIGHT");
        ex("Diamond Push Up", "CHEST", "BODYWEIGHT");
        ex("Chest Dip", "CHEST", "BODYWEIGHT");

        // BACK
        ex("Barbell Row", "BACK", "WEIGHT_REPS");
        ex("Dumbbell Row", "BACK", "WEIGHT_REPS");
        ex("T-Bar Row", "BACK", "WEIGHT_REPS");
        ex("Seated Cable Row", "BACK", "WEIGHT_REPS");
        ex("Lat Pulldown", "BACK", "WEIGHT_REPS");
        ex("Wide Grip Lat Pulldown", "BACK", "WEIGHT_REPS");
        ex("Close Grip Lat Pulldown", "BACK", "WEIGHT_REPS");
        ex("Pull Up", "BACK", "BODYWEIGHT");
        ex("Chin Up", "BACK", "BODYWEIGHT");
        ex("Deadlift", "BACK", "WEIGHT_REPS");
        ex("Romanian Deadlift", "BACK", "WEIGHT_REPS");
        ex("Hyperextension", "BACK", "BODYWEIGHT");
        ex("Face Pull", "BACK", "WEIGHT_REPS");
        ex("Straight Arm Pulldown", "BACK", "WEIGHT_REPS");
        ex("Machine Row", "BACK", "WEIGHT_REPS");

        // SHOULDERS
        ex("Overhead Press", "SHOULDERS", "WEIGHT_REPS");
        ex("Dumbbell Shoulder Press", "SHOULDERS", "WEIGHT_REPS");
        ex("Arnold Press", "SHOULDERS", "WEIGHT_REPS");
        ex("Lateral Raise", "SHOULDERS", "WEIGHT_REPS");
        ex("Front Raise", "SHOULDERS", "WEIGHT_REPS");
        ex("Rear Delt Fly", "SHOULDERS", "WEIGHT_REPS");
        ex("Cable Lateral Raise", "SHOULDERS", "WEIGHT_REPS");
        ex("Upright Row", "SHOULDERS", "WEIGHT_REPS");
        ex("Machine Shoulder Press", "SHOULDERS", "WEIGHT_REPS");
        ex("Shrugs", "SHOULDERS", "WEIGHT_REPS");
        ex("Dumbbell Shrugs", "SHOULDERS", "WEIGHT_REPS");

        // BICEPS
        ex("Barbell Curl", "BICEPS", "WEIGHT_REPS");
        ex("Dumbbell Curl", "BICEPS", "WEIGHT_REPS");
        ex("Hammer Curl", "BICEPS", "WEIGHT_REPS");
        ex("Preacher Curl", "BICEPS", "WEIGHT_REPS");
        ex("Incline Dumbbell Curl", "BICEPS", "WEIGHT_REPS");
        ex("Cable Curl", "BICEPS", "WEIGHT_REPS");
        ex("Concentration Curl", "BICEPS", "WEIGHT_REPS");
        ex("EZ Bar Curl", "BICEPS", "WEIGHT_REPS");
        ex("Spider Curl", "BICEPS", "WEIGHT_REPS");
        ex("Reverse Curl", "BICEPS", "WEIGHT_REPS");

        // TRICEPS
        ex("Tricep Pushdown", "TRICEPS", "WEIGHT_REPS");
        ex("Rope Pushdown", "TRICEPS", "WEIGHT_REPS");
        ex("Skull Crushers", "TRICEPS", "WEIGHT_REPS");
        ex("Close Grip Bench Press", "TRICEPS", "WEIGHT_REPS");
        ex("Overhead Tricep Extension", "TRICEPS", "WEIGHT_REPS");
        ex("Dumbbell Kickback", "TRICEPS", "WEIGHT_REPS");
        ex("Dip", "TRICEPS", "BODYWEIGHT");
        ex("Diamond Push Up", "TRICEPS", "BODYWEIGHT");
        ex("Cable Overhead Extension", "TRICEPS", "WEIGHT_REPS");

        // LEGS
        ex("Barbell Squat", "LEGS", "WEIGHT_REPS");
        ex("Front Squat", "LEGS", "WEIGHT_REPS");
        ex("Goblet Squat", "LEGS", "WEIGHT_REPS");
        ex("Leg Press", "LEGS", "WEIGHT_REPS");
        ex("Hack Squat", "LEGS", "WEIGHT_REPS");
        ex("Leg Extension", "LEGS", "WEIGHT_REPS");
        ex("Leg Curl", "LEGS", "WEIGHT_REPS");
        ex("Seated Leg Curl", "LEGS", "WEIGHT_REPS");
        ex("Bulgarian Split Squat", "LEGS", "WEIGHT_REPS");
        ex("Lunges", "LEGS", "WEIGHT_REPS");
        ex("Walking Lunges", "LEGS", "WEIGHT_REPS");
        ex("Calf Raise", "LEGS", "WEIGHT_REPS");
        ex("Seated Calf Raise", "LEGS", "WEIGHT_REPS");
        ex("Hip Thrust", "LEGS", "WEIGHT_REPS");
        ex("Sumo Deadlift", "LEGS", "WEIGHT_REPS");
        ex("Step Up", "LEGS", "WEIGHT_REPS");

        // ABS
        ex("Crunch", "ABS", "BODYWEIGHT");
        ex("Sit Up", "ABS", "BODYWEIGHT");
        ex("Plank", "ABS", "TIME");
        ex("Side Plank", "ABS", "TIME");
        ex("Hanging Leg Raise", "ABS", "BODYWEIGHT");
        ex("Cable Crunch", "ABS", "WEIGHT_REPS");
        ex("Ab Wheel Rollout", "ABS", "BODYWEIGHT");
        ex("Russian Twist", "ABS", "WEIGHT_REPS");
        ex("Mountain Climbers", "ABS", "BODYWEIGHT");
        ex("Bicycle Crunch", "ABS", "BODYWEIGHT");
        ex("Leg Raise", "ABS", "BODYWEIGHT");
        ex("Decline Sit Up", "ABS", "BODYWEIGHT");

        // CARDIO
        ex("Treadmill Running", "CARDIO", "DISTANCE");
        ex("Cycling", "CARDIO", "DISTANCE");
        ex("Rowing Machine", "CARDIO", "DISTANCE");
        ex("Elliptical", "CARDIO", "TIME");
        ex("Jump Rope", "CARDIO", "TIME");
        ex("Stair Climber", "CARDIO", "TIME");
        ex("Swimming", "CARDIO", "DISTANCE");
        ex("Battle Ropes", "CARDIO", "TIME");
        ex("Burpees", "CARDIO", "BODYWEIGHT");
        ex("Jumping Jacks", "CARDIO", "BODYWEIGHT");
    }

    private void ex(String name, String category, String type) {
        exerciseRepository.save(Exercise.builder()
                .name(name).category(category).exerciseType(type).weightUnit("KG").isCustom(false).build());
    }

    private void loadFoods() {
        // === NORTH INDIAN ===
        f("Roti / Chapati", "NORTH_INDIAN", "1 piece (40g)", 120, 3.5, 20, 3.5, 2);
        f("Paratha (Plain)", "NORTH_INDIAN", "1 piece (60g)", 180, 4, 25, 7, 1.5);
        f("Aloo Paratha", "NORTH_INDIAN", "1 piece (80g)", 220, 5, 30, 9, 2);
        f("Gobi Paratha", "NORTH_INDIAN", "1 piece (80g)", 200, 5, 28, 8, 2.5);
        f("Paneer Paratha", "NORTH_INDIAN", "1 piece (90g)", 260, 10, 28, 12, 1.5);
        f("Methi Paratha", "NORTH_INDIAN", "1 piece (70g)", 190, 5, 26, 7, 3);
        f("Naan", "NORTH_INDIAN", "1 piece (90g)", 260, 7, 45, 5, 2);
        f("Butter Naan", "NORTH_INDIAN", "1 piece (100g)", 310, 8, 46, 10, 2);
        f("Garlic Naan", "NORTH_INDIAN", "1 piece (95g)", 300, 8, 47, 9, 2);
        f("Kulcha", "NORTH_INDIAN", "1 piece (80g)", 250, 6, 40, 7, 1.5);
        f("Puri", "NORTH_INDIAN", "1 piece (25g)", 100, 2, 12, 5, 0.5);
        f("Bhatura", "NORTH_INDIAN", "1 piece (60g)", 200, 4, 28, 8, 1);
        f("Dal Makhani", "NORTH_INDIAN", "1 cup (200g)", 230, 12, 28, 8, 5);
        f("Dal Tadka", "NORTH_INDIAN", "1 cup (200g)", 180, 10, 25, 5, 6);
        f("Dal Fry", "NORTH_INDIAN", "1 cup (200g)", 170, 10, 24, 4, 5);
        f("Rajma", "NORTH_INDIAN", "1 cup (200g)", 210, 13, 35, 3, 8);
        f("Chole / Chana Masala", "NORTH_INDIAN", "1 cup (200g)", 220, 11, 32, 6, 7);
        f("Kadhi Pakora", "NORTH_INDIAN", "1 cup (200g)", 190, 7, 18, 10, 2);
        f("Palak Paneer", "NORTH_INDIAN", "1 cup (200g)", 240, 14, 10, 16, 3);
        f("Paneer Butter Masala", "NORTH_INDIAN", "1 cup (200g)", 350, 16, 14, 26, 2);
        f("Paneer Tikka Masala", "NORTH_INDIAN", "1 cup (200g)", 300, 16, 12, 22, 2);
        f("Shahi Paneer", "NORTH_INDIAN", "1 cup (200g)", 340, 15, 13, 25, 2);
        f("Malai Kofta", "NORTH_INDIAN", "1 cup (200g)", 320, 10, 20, 22, 2);
        f("Matar Paneer", "NORTH_INDIAN", "1 cup (200g)", 260, 14, 16, 16, 4);
        f("Paneer Bhurji", "NORTH_INDIAN", "1 cup (150g)", 280, 18, 8, 20, 1);
        f("Aloo Gobi", "NORTH_INDIAN", "1 cup (200g)", 160, 4, 22, 6, 4);
        f("Aloo Matar", "NORTH_INDIAN", "1 cup (200g)", 180, 5, 25, 7, 4);
        f("Aloo Jeera", "NORTH_INDIAN", "1 cup (200g)", 170, 3, 24, 7, 3);
        f("Bhindi Masala", "NORTH_INDIAN", "1 cup (200g)", 140, 4, 15, 7, 5);
        f("Baingan Bharta", "NORTH_INDIAN", "1 cup (200g)", 130, 3, 14, 7, 5);
        f("Mixed Veg Curry", "NORTH_INDIAN", "1 cup (200g)", 150, 5, 18, 7, 4);
        f("Lauki Ki Sabzi", "NORTH_INDIAN", "1 cup (200g)", 90, 2, 10, 5, 2);
        f("Tinda Masala", "NORTH_INDIAN", "1 cup (200g)", 100, 2, 12, 5, 2);
        f("Arbi Masala", "NORTH_INDIAN", "1 cup (200g)", 180, 3, 28, 7, 3);
        f("Gajar Matar", "NORTH_INDIAN", "1 cup (200g)", 130, 4, 18, 5, 4);
        f("Sarson Ka Saag", "NORTH_INDIAN", "1 cup (200g)", 160, 6, 12, 10, 5);
        f("Butter Chicken", "NORTH_INDIAN", "1 cup (200g)", 380, 28, 12, 24, 1);
        f("Chicken Curry", "NORTH_INDIAN", "1 cup (200g)", 300, 26, 10, 18, 1);
        f("Chicken Tikka Masala", "NORTH_INDIAN", "1 cup (200g)", 350, 30, 12, 20, 1);
        f("Mutton Curry", "NORTH_INDIAN", "1 cup (200g)", 380, 28, 8, 26, 1);
        f("Mutton Rogan Josh", "NORTH_INDIAN", "1 cup (200g)", 360, 26, 10, 24, 1);
        f("Keema Matar", "NORTH_INDIAN", "1 cup (200g)", 320, 24, 14, 20, 3);
        f("Egg Curry", "NORTH_INDIAN", "1 cup (200g)", 250, 16, 10, 16, 1);
        f("Fish Curry (North)", "NORTH_INDIAN", "1 cup (200g)", 240, 22, 8, 14, 1);
        f("Tandoori Chicken", "NORTH_INDIAN", "1 leg piece", 260, 28, 4, 14, 0);
        f("Chicken Tikka", "NORTH_INDIAN", "6 pieces (150g)", 250, 30, 4, 12, 0);
        f("Seekh Kebab", "NORTH_INDIAN", "2 pieces (100g)", 220, 18, 4, 14, 0);
        f("Chole Bhature", "NORTH_INDIAN", "1 plate", 450, 14, 55, 20, 7);

        // === SOUTH INDIAN ===
        f("Idli", "SOUTH_INDIAN", "2 pieces (100g)", 130, 4, 24, 1.5, 1);
        f("Masala Dosa", "SOUTH_INDIAN", "1 piece (150g)", 250, 6, 35, 10, 2);
        f("Plain Dosa", "SOUTH_INDIAN", "1 piece (100g)", 170, 4, 28, 5, 1);
        f("Rava Dosa", "SOUTH_INDIAN", "1 piece (120g)", 200, 4, 30, 7, 1);
        f("Neer Dosa", "SOUTH_INDIAN", "1 piece (80g)", 120, 2, 22, 3, 0.5);
        f("Set Dosa", "SOUTH_INDIAN", "2 pieces (120g)", 180, 5, 32, 4, 1);
        f("Uttapam", "SOUTH_INDIAN", "1 piece (150g)", 200, 6, 30, 6, 2);
        f("Onion Uttapam", "SOUTH_INDIAN", "1 piece (160g)", 220, 6, 32, 7, 2);
        f("Medu Vada", "SOUTH_INDIAN", "2 pieces (80g)", 200, 8, 20, 10, 3);
        f("Sambar", "SOUTH_INDIAN", "1 cup (200g)", 130, 7, 18, 3, 4);
        f("Rasam", "SOUTH_INDIAN", "1 cup (200g)", 60, 2, 10, 1, 1);
        f("Coconut Chutney", "SOUTH_INDIAN", "2 tbsp (30g)", 60, 1, 4, 5, 1);
        f("Tomato Chutney", "SOUTH_INDIAN", "2 tbsp (30g)", 35, 1, 4, 2, 1);
        f("Pongal (Ven)", "SOUTH_INDIAN", "1 cup (200g)", 220, 6, 32, 8, 2);
        f("Upma", "SOUTH_INDIAN", "1 cup (200g)", 200, 5, 28, 8, 2);
        f("Poha", "SOUTH_INDIAN", "1 cup (200g)", 180, 4, 30, 5, 1.5);
        f("Lemon Rice", "SOUTH_INDIAN", "1 cup (200g)", 230, 4, 38, 7, 1);
        f("Tamarind Rice", "SOUTH_INDIAN", "1 cup (200g)", 250, 4, 40, 8, 1);
        f("Curd Rice", "SOUTH_INDIAN", "1 cup (200g)", 200, 5, 30, 6, 0.5);
        f("Bisi Bele Bath", "SOUTH_INDIAN", "1 cup (200g)", 260, 8, 38, 8, 3);
        f("Puliyodarai", "SOUTH_INDIAN", "1 cup (200g)", 240, 4, 38, 8, 1);
        f("Appam", "SOUTH_INDIAN", "1 piece (60g)", 120, 2, 20, 3, 0.5);
        f("Puttu", "SOUTH_INDIAN", "1 cup (150g)", 240, 4, 40, 7, 3);
        f("Kozhukattai", "SOUTH_INDIAN", "3 pieces (90g)", 180, 4, 30, 5, 2);
        f("Pesarattu", "SOUTH_INDIAN", "1 piece (120g)", 170, 8, 22, 5, 3);
        f("Avial", "SOUTH_INDIAN", "1 cup (200g)", 160, 4, 14, 10, 4);
        f("Poriyal / Thoran", "SOUTH_INDIAN", "1 cup (150g)", 120, 3, 10, 8, 4);
        f("Kootu", "SOUTH_INDIAN", "1 cup (200g)", 150, 7, 18, 5, 4);
        f("Fish Fry (South)", "SOUTH_INDIAN", "2 pieces (100g)", 200, 20, 6, 10, 0);
        f("Chicken Chettinad", "SOUTH_INDIAN", "1 cup (200g)", 320, 28, 8, 20, 1);

        // === RICE DISHES ===
        f("Plain Rice (Steamed)", "RICE_DISHES", "1 cup (200g)", 240, 4, 52, 0.5, 0.5);
        f("Jeera Rice", "RICE_DISHES", "1 cup (200g)", 260, 5, 46, 6, 1);
        f("Chicken Biryani", "RICE_DISHES", "1 plate (250g)", 400, 22, 50, 12, 1);
        f("Mutton Biryani", "RICE_DISHES", "1 plate (250g)", 450, 24, 48, 18, 1);
        f("Veg Biryani", "RICE_DISHES", "1 plate (250g)", 320, 8, 52, 10, 3);
        f("Egg Biryani", "RICE_DISHES", "1 plate (250g)", 370, 16, 50, 12, 1);
        f("Hyderabadi Biryani", "RICE_DISHES", "1 plate (300g)", 500, 26, 55, 20, 1);
        f("Lucknowi Biryani", "RICE_DISHES", "1 plate (300g)", 480, 24, 54, 18, 1);
        f("Pulao", "RICE_DISHES", "1 cup (200g)", 250, 5, 42, 7, 1.5);
        f("Veg Pulao", "RICE_DISHES", "1 cup (200g)", 240, 5, 40, 7, 2);
        f("Paneer Fried Rice", "RICE_DISHES", "1 plate (250g)", 380, 14, 48, 14, 2);
        f("Chicken Fried Rice", "RICE_DISHES", "1 plate (250g)", 400, 20, 48, 14, 1);
        f("Egg Fried Rice", "RICE_DISHES", "1 plate (250g)", 370, 14, 48, 12, 1);
        f("Khichdi", "RICE_DISHES", "1 cup (200g)", 200, 8, 30, 5, 3);
        f("Masala Khichdi", "RICE_DISHES", "1 cup (200g)", 230, 9, 32, 7, 3);

        // === LENTILS & DALS ===
        f("Toor Dal (Arhar)", "LENTILS", "1 cup cooked (200g)", 170, 12, 28, 2, 5);
        f("Moong Dal", "LENTILS", "1 cup cooked (200g)", 160, 11, 26, 1.5, 4);
        f("Moong Dal Yellow", "LENTILS", "1 cup cooked (200g)", 150, 10, 24, 1.5, 3);
        f("Masoor Dal (Red Lentil)", "LENTILS", "1 cup cooked (200g)", 170, 12, 28, 1, 5);
        f("Chana Dal", "LENTILS", "1 cup cooked (200g)", 190, 12, 30, 3, 6);
        f("Urad Dal", "LENTILS", "1 cup cooked (200g)", 180, 14, 26, 2, 5);
        f("Mixed Dal", "LENTILS", "1 cup cooked (200g)", 175, 12, 27, 2, 5);
        f("Dal Palak", "LENTILS", "1 cup (200g)", 160, 10, 22, 4, 5);
        f("Black Chana", "LENTILS", "1 cup cooked (200g)", 210, 13, 32, 4, 8);
        f("White Chana", "LENTILS", "1 cup cooked (200g)", 200, 12, 30, 3, 7);
        f("Lobiya / Black Eyed Peas", "LENTILS", "1 cup cooked (200g)", 200, 13, 30, 2, 7);
        f("Sprouted Moong", "LENTILS", "1 cup (100g)", 70, 7, 10, 0.5, 3);

        // === SNACKS ===
        f("Samosa", "SNACKS", "1 piece (80g)", 250, 5, 28, 14, 2);
        f("Veg Samosa", "SNACKS", "1 piece (80g)", 240, 4, 28, 13, 2);
        f("Onion Pakora", "SNACKS", "4 pieces (80g)", 200, 4, 18, 12, 2);
        f("Paneer Pakora", "SNACKS", "4 pieces (100g)", 280, 12, 18, 18, 1);
        f("Bread Pakora", "SNACKS", "1 piece (60g)", 180, 4, 20, 10, 1);
        f("Aloo Tikki", "SNACKS", "1 piece (60g)", 150, 3, 18, 7, 1.5);
        f("Vada Pav", "SNACKS", "1 piece", 280, 5, 35, 13, 2);
        f("Pav Bhaji", "SNACKS", "1 plate", 400, 10, 48, 18, 4);
        f("Bhel Puri", "SNACKS", "1 plate (150g)", 220, 5, 32, 8, 3);
        f("Sev Puri", "SNACKS", "6 pieces (120g)", 240, 4, 28, 12, 2);
        f("Pani Puri / Golgappa", "SNACKS", "6 pieces", 180, 3, 26, 7, 2);
        f("Dahi Puri", "SNACKS", "6 pieces", 250, 5, 30, 12, 2);
        f("Ragda Pattice", "SNACKS", "1 plate", 350, 10, 40, 16, 4);
        f("Dabeli", "SNACKS", "1 piece", 240, 5, 32, 10, 2);
        f("Misal Pav", "SNACKS", "1 plate", 380, 14, 42, 16, 6);
        f("Kachori", "SNACKS", "1 piece (50g)", 200, 4, 22, 11, 2);
        f("Dahi Vada", "SNACKS", "2 pieces (150g)", 220, 8, 22, 12, 2);
        f("Dhokla", "SNACKS", "4 pieces (100g)", 160, 5, 22, 6, 2);
        f("Khandvi", "SNACKS", "4 pieces (80g)", 140, 5, 16, 6, 1);
        f("Thepla", "SNACKS", "1 piece (40g)", 120, 3, 16, 5, 1.5);
        f("Khakhra", "SNACKS", "2 pieces (30g)", 110, 3, 16, 4, 1.5);
        f("Murukku / Chakli", "SNACKS", "5 pieces (30g)", 140, 2, 16, 7, 1);
        f("Banana Chips", "SNACKS", "10 chips (30g)", 150, 1, 18, 8, 1);
        f("Namak Para", "SNACKS", "10 pieces (30g)", 140, 2, 16, 7, 0.5);
        f("Mathri", "SNACKS", "4 pieces (40g)", 180, 3, 18, 10, 1);
        f("Aloo Bhujia", "SNACKS", "30g", 160, 4, 14, 10, 2);
        f("Mixture Namkeen", "SNACKS", "30g", 150, 4, 14, 9, 1.5);

        // === PROTEINS ===
        f("Chicken Breast (Grilled)", "PROTEINS", "100g", 165, 31, 0, 3.6, 0);
        f("Chicken Thigh (Grilled)", "PROTEINS", "100g", 209, 26, 0, 11, 0);
        f("Chicken Leg (Tandoori)", "PROTEINS", "1 piece (150g)", 260, 28, 4, 14, 0);
        f("Mutton (Cooked)", "PROTEINS", "100g", 250, 25, 0, 16, 0);
        f("Fish (Rohu fried)", "PROTEINS", "100g", 190, 22, 4, 10, 0);
        f("Fish (Pomfret fried)", "PROTEINS", "100g", 200, 22, 5, 10, 0);
        f("Prawns (Cooked)", "PROTEINS", "100g", 100, 20, 1, 1.5, 0);
        f("Egg (Boiled)", "PROTEINS", "1 large (50g)", 78, 6, 0.5, 5, 0);
        f("Egg (Fried)", "PROTEINS", "1 large", 95, 6, 0.5, 7, 0);
        f("Egg Omelette", "PROTEINS", "2 eggs", 200, 14, 1, 15, 0);
        f("Egg Bhurji", "PROTEINS", "2 eggs (150g)", 220, 14, 4, 16, 0.5);
        f("Paneer (Raw)", "PROTEINS", "100g", 265, 18, 4, 20, 0);
        f("Tofu", "PROTEINS", "100g", 76, 8, 2, 4.5, 0.5);
        f("Soya Chunks (Cooked)", "PROTEINS", "1 cup (100g)", 170, 26, 12, 2, 4);
        f("Whey Protein (1 scoop)", "PROTEINS", "30g", 120, 24, 3, 1.5, 0);
        f("Peanuts", "PROTEINS", "30g", 170, 7, 5, 14, 2.5);
        f("Almonds", "PROTEINS", "10 pieces (15g)", 85, 3, 3, 7, 1.5);
        f("Cashews", "PROTEINS", "10 pieces (15g)", 80, 2.5, 4.5, 6, 0.5);
        f("Walnuts", "PROTEINS", "5 halves (15g)", 100, 2.5, 2, 9.5, 1);

        // === DAIRY ===
        f("Whole Milk", "DAIRY", "1 glass (250ml)", 150, 8, 12, 8, 0);
        f("Toned Milk", "DAIRY", "1 glass (250ml)", 120, 8, 12, 4.5, 0);
        f("Skimmed Milk", "DAIRY", "1 glass (250ml)", 85, 8, 12, 0.5, 0);
        f("Curd / Dahi", "DAIRY", "1 cup (200g)", 120, 6, 8, 7, 0);
        f("Low Fat Curd", "DAIRY", "1 cup (200g)", 90, 6, 8, 3, 0);
        f("Greek Yogurt", "DAIRY", "1 cup (200g)", 130, 20, 8, 2, 0);
        f("Lassi (Sweet)", "DAIRY", "1 glass (250ml)", 180, 6, 28, 5, 0);
        f("Lassi (Salted)", "DAIRY", "1 glass (250ml)", 120, 6, 10, 5, 0);
        f("Buttermilk / Chaas", "DAIRY", "1 glass (250ml)", 40, 3, 4, 1, 0);
        f("Paneer (100g)", "DAIRY", "100g", 265, 18, 4, 20, 0);
        f("Ghee", "DAIRY", "1 tsp (5g)", 45, 0, 0, 5, 0);
        f("Butter", "DAIRY", "1 tbsp (14g)", 100, 0, 0, 11, 0);
        f("Cream (Fresh)", "DAIRY", "1 tbsp (15g)", 52, 0.3, 0.4, 5.5, 0);
        f("Cheese Slice", "DAIRY", "1 slice (20g)", 60, 4, 0.5, 5, 0);
        f("Cottage Cheese / Chenna", "DAIRY", "100g", 175, 12, 3, 13, 0);

        // === FRUITS ===
        f("Banana", "FRUITS", "1 medium (120g)", 105, 1.3, 27, 0.4, 3);
        f("Apple", "FRUITS", "1 medium (180g)", 95, 0.5, 25, 0.3, 4);
        f("Mango", "FRUITS", "1 cup sliced (165g)", 100, 1, 25, 0.6, 3);
        f("Papaya", "FRUITS", "1 cup (140g)", 55, 0.8, 14, 0.2, 2.5);
        f("Guava", "FRUITS", "1 medium (100g)", 68, 2.5, 14, 1, 5);
        f("Orange", "FRUITS", "1 medium (130g)", 62, 1.2, 15, 0.2, 3);
        f("Watermelon", "FRUITS", "1 cup (150g)", 46, 0.9, 11, 0.2, 0.6);
        f("Pomegranate", "FRUITS", "1 cup seeds (175g)", 145, 3, 33, 2, 7);
        f("Grapes", "FRUITS", "1 cup (150g)", 104, 1, 27, 0.2, 1.4);
        f("Pineapple", "FRUITS", "1 cup (165g)", 82, 0.9, 22, 0.2, 2.3);
        f("Chickoo / Sapota", "FRUITS", "1 medium (100g)", 83, 0.4, 20, 1.1, 5);
        f("Jackfruit", "FRUITS", "1 cup (165g)", 155, 2.8, 40, 1, 2.5);
        f("Lychee", "FRUITS", "10 pieces (100g)", 66, 0.8, 17, 0.4, 1.3);
        f("Sweet Lime / Mosambi", "FRUITS", "1 glass juice (200ml)", 90, 1, 22, 0, 0.5);
        f("Coconut (Fresh)", "FRUITS", "50g", 175, 1.5, 7.5, 17, 4.5);
        f("Dates (Khajoor)", "FRUITS", "3 pieces (25g)", 70, 0.5, 18, 0.1, 2);
        f("Raisins (Kishmish)", "FRUITS", "30g", 85, 0.9, 22, 0.1, 1);
        f("Dried Figs (Anjeer)", "FRUITS", "3 pieces (25g)", 65, 0.8, 16, 0.2, 2.5);

        // === GRAINS & CEREALS ===
        f("Wheat Flour (Atta)", "GRAINS", "100g", 340, 12, 72, 2, 11);
        f("White Rice (Raw)", "GRAINS", "100g", 360, 7, 80, 0.5, 0.5);
        f("Brown Rice (Raw)", "GRAINS", "100g", 360, 8, 76, 2.7, 3.5);
        f("Oats", "GRAINS", "100g", 389, 17, 66, 7, 11);
        f("Oats Porridge", "GRAINS", "1 bowl (200g)", 180, 7, 28, 4, 4);
        f("Muesli", "GRAINS", "50g", 190, 5, 32, 5, 3);
        f("Cornflakes", "GRAINS", "30g + milk", 170, 5, 28, 4, 1);
        f("Bajra / Pearl Millet", "GRAINS", "100g", 360, 12, 67, 5, 1.2);
        f("Jowar / Sorghum", "GRAINS", "100g", 349, 11, 73, 3, 7);
        f("Ragi / Finger Millet", "GRAINS", "100g", 328, 7, 72, 1.3, 12);
        f("Quinoa", "GRAINS", "100g cooked", 120, 4, 21, 2, 2.8);
        f("Semolina / Sooji / Rava", "GRAINS", "100g", 360, 13, 73, 1, 3.5);
        f("Besan / Gram Flour", "GRAINS", "100g", 387, 22, 58, 7, 10);
        f("Maida (Refined Flour)", "GRAINS", "100g", 366, 10, 76, 1, 2.7);
        f("Popcorn (Plain)", "GRAINS", "30g", 110, 3, 20, 2, 3.5);

        // === BEVERAGES ===
        f("Chai / Tea (with milk)", "BEVERAGES", "1 cup (150ml)", 60, 2, 8, 2, 0);
        f("Black Tea", "BEVERAGES", "1 cup (200ml)", 2, 0, 0.5, 0, 0);
        f("Green Tea", "BEVERAGES", "1 cup (200ml)", 2, 0, 0.5, 0, 0);
        f("Filter Coffee (South Indian)", "BEVERAGES", "1 cup (150ml)", 80, 2, 10, 3, 0);
        f("Black Coffee", "BEVERAGES", "1 cup (200ml)", 2, 0, 0, 0, 0);
        f("Nimbu Pani / Lemon Water", "BEVERAGES", "1 glass (250ml)", 40, 0, 10, 0, 0);
        f("Coconut Water", "BEVERAGES", "1 glass (250ml)", 45, 2, 9, 0.5, 2.5);
        f("Mango Shake", "BEVERAGES", "1 glass (300ml)", 200, 5, 34, 5, 2);
        f("Banana Shake", "BEVERAGES", "1 glass (300ml)", 220, 8, 35, 6, 2);
        f("Almond Milk", "BEVERAGES", "1 glass (250ml)", 40, 1, 2, 3, 0.5);
        f("Jal Jeera", "BEVERAGES", "1 glass (200ml)", 30, 0.5, 6, 0.3, 0.5);
        f("Aam Panna", "BEVERAGES", "1 glass (200ml)", 80, 0.5, 19, 0.2, 0.5);
        f("Thandai", "BEVERAGES", "1 glass (200ml)", 200, 5, 24, 10, 1);
        f("Badam Milk", "BEVERAGES", "1 glass (250ml)", 200, 7, 24, 9, 1);
        f("Sugarcane Juice", "BEVERAGES", "1 glass (250ml)", 180, 0.5, 44, 0, 0);

        // === SWEETS ===
        f("Gulab Jamun", "SWEETS", "2 pieces (80g)", 300, 4, 40, 14, 0.5);
        f("Rasgulla", "SWEETS", "2 pieces (80g)", 180, 4, 30, 5, 0);
        f("Jalebi", "SWEETS", "3 pieces (60g)", 250, 2, 40, 10, 0);
        f("Ladoo (Besan)", "SWEETS", "1 piece (40g)", 180, 4, 18, 10, 1);
        f("Ladoo (Motichoor)", "SWEETS", "1 piece (35g)", 160, 3, 20, 8, 0.5);
        f("Barfi (Kaju)", "SWEETS", "1 piece (30g)", 140, 2, 16, 8, 0.5);
        f("Barfi (Milk)", "SWEETS", "1 piece (30g)", 130, 3, 15, 7, 0);
        f("Halwa (Suji)", "SWEETS", "1 serving (80g)", 250, 3, 30, 14, 0.5);
        f("Halwa (Gajar)", "SWEETS", "1 serving (100g)", 300, 5, 30, 18, 2);
        f("Halwa (Moong Dal)", "SWEETS", "1 serving (80g)", 280, 6, 28, 16, 2);
        f("Kheer", "SWEETS", "1 cup (200g)", 250, 6, 34, 10, 0.5);
        f("Payasam", "SWEETS", "1 cup (200g)", 280, 6, 38, 12, 0.5);
        f("Rasmalai", "SWEETS", "2 pieces (100g)", 240, 6, 26, 12, 0);
        f("Peda", "SWEETS", "2 pieces (30g)", 130, 3, 14, 7, 0);
        f("Sandesh", "SWEETS", "2 pieces (50g)", 140, 4, 18, 6, 0);
        f("Mysore Pak", "SWEETS", "1 piece (40g)", 220, 3, 20, 14, 1);
        f("Imarti", "SWEETS", "1 piece (40g)", 200, 2, 28, 10, 0.5);
        f("Rabri", "SWEETS", "1 cup (150g)", 300, 6, 28, 18, 0);
        f("Kulfi", "SWEETS", "1 piece (80g)", 180, 4, 20, 10, 0);
        f("Phirni", "SWEETS", "1 cup (150g)", 200, 4, 28, 8, 0.5);

        // === STREET FOOD ===
        f("Chaat (Mixed)", "STREET_FOOD", "1 plate (150g)", 250, 5, 32, 12, 3);
        f("Aloo Chaat", "STREET_FOOD", "1 plate (150g)", 220, 4, 28, 10, 3);
        f("Papdi Chaat", "STREET_FOOD", "1 plate (150g)", 280, 5, 34, 14, 2);
        f("Ragda Pattice", "STREET_FOOD", "1 plate (200g)", 350, 10, 40, 16, 4);
        f("Pav Bhaji", "STREET_FOOD", "1 plate", 400, 10, 48, 18, 4);
        f("Chole Kulche", "STREET_FOOD", "1 plate", 420, 14, 52, 18, 6);
        f("Egg Roll", "STREET_FOOD", "1 piece", 320, 14, 35, 14, 2);
        f("Chicken Roll", "STREET_FOOD", "1 piece", 380, 20, 35, 18, 2);
        f("Paneer Roll", "STREET_FOOD", "1 piece", 360, 14, 36, 18, 2);
        f("Momos (Veg, Steamed)", "STREET_FOOD", "6 pieces", 200, 5, 28, 7, 2);
        f("Momos (Chicken, Steamed)", "STREET_FOOD", "6 pieces", 240, 12, 24, 10, 1);
        f("Momos (Fried)", "STREET_FOOD", "6 pieces", 300, 8, 28, 16, 1.5);
        f("Spring Roll", "STREET_FOOD", "2 pieces", 240, 4, 24, 14, 1.5);
        f("Corn on the Cob", "STREET_FOOD", "1 piece (150g)", 130, 4, 22, 3, 3);

        // === INTERNATIONAL COMMON ===
        f("White Bread", "INTERNATIONAL", "2 slices (50g)", 130, 4, 24, 1.5, 1);
        f("Brown Bread", "INTERNATIONAL", "2 slices (50g)", 120, 5, 22, 2, 3);
        f("Multigrain Bread", "INTERNATIONAL", "2 slices (50g)", 125, 5, 22, 2, 3);
        f("Butter Toast", "INTERNATIONAL", "2 slices", 200, 4, 24, 10, 1);
        f("Sandwich (Veg)", "INTERNATIONAL", "1 piece", 250, 7, 30, 11, 3);
        f("Sandwich (Chicken)", "INTERNATIONAL", "1 piece", 320, 18, 30, 14, 2);
        f("Grilled Cheese Sandwich", "INTERNATIONAL", "1 piece", 340, 12, 28, 20, 1);
        f("Pasta (Penne Arrabiata)", "INTERNATIONAL", "1 plate (250g)", 350, 10, 55, 10, 3);
        f("Pasta (White Sauce)", "INTERNATIONAL", "1 plate (250g)", 420, 12, 52, 18, 2);
        f("Pasta (Aglio Olio)", "INTERNATIONAL", "1 plate (250g)", 380, 10, 54, 14, 2);
        f("Maggi Noodles", "INTERNATIONAL", "1 pack (70g)", 310, 7, 42, 13, 2);
        f("Chow Mein (Veg)", "INTERNATIONAL", "1 plate (250g)", 340, 8, 48, 13, 3);
        f("Chow Mein (Chicken)", "INTERNATIONAL", "1 plate (250g)", 400, 18, 46, 16, 2);
        f("Pizza (Margherita)", "INTERNATIONAL", "1 slice (100g)", 270, 11, 33, 10, 2);
        f("Pizza (Chicken)", "INTERNATIONAL", "1 slice (120g)", 300, 14, 33, 12, 2);
        f("Burger (Veg)", "INTERNATIONAL", "1 piece", 350, 10, 40, 16, 3);
        f("Burger (Chicken)", "INTERNATIONAL", "1 piece", 420, 22, 38, 20, 2);
        f("French Fries", "INTERNATIONAL", "medium (120g)", 340, 4, 42, 17, 3);
        f("Garlic Bread", "INTERNATIONAL", "2 pieces", 200, 4, 24, 10, 1);
        f("Caesar Salad", "INTERNATIONAL", "1 bowl (200g)", 180, 8, 10, 12, 2);
        f("Corn Soup", "INTERNATIONAL", "1 bowl (200ml)", 120, 4, 16, 5, 1);
        f("Tomato Soup", "INTERNATIONAL", "1 bowl (200ml)", 90, 2, 14, 3, 2);
        f("Hot & Sour Soup", "INTERNATIONAL", "1 bowl (200ml)", 80, 3, 10, 3, 1);
        f("Manchurian (Veg)", "INTERNATIONAL", "1 plate (200g)", 280, 5, 32, 14, 2);
        f("Manchurian (Chicken)", "INTERNATIONAL", "1 plate (200g)", 340, 16, 28, 18, 1);
        f("Fried Rice (Veg)", "INTERNATIONAL", "1 plate (250g)", 340, 8, 50, 12, 2);
        f("Schezwan Fried Rice", "INTERNATIONAL", "1 plate (250g)", 380, 8, 52, 14, 2);
        f("Macaroni & Cheese", "INTERNATIONAL", "1 cup (200g)", 380, 14, 38, 18, 1);
        f("Pancakes", "INTERNATIONAL", "2 pieces (120g)", 280, 6, 36, 12, 1);
        f("Waffles", "INTERNATIONAL", "1 piece (100g)", 310, 6, 38, 14, 1);
        f("Cereal with Milk", "INTERNATIONAL", "1 bowl", 250, 8, 42, 5, 2);
        f("Oatmeal with Banana", "INTERNATIONAL", "1 bowl (250g)", 250, 8, 42, 5, 5);
        f("Smoothie Bowl", "INTERNATIONAL", "1 bowl (300g)", 280, 8, 44, 8, 5);
        f("Protein Bar", "INTERNATIONAL", "1 bar (60g)", 220, 20, 22, 8, 3);
        f("Energy Bar", "INTERNATIONAL", "1 bar (40g)", 170, 4, 26, 6, 2);
        f("Trail Mix", "INTERNATIONAL", "30g", 150, 4, 14, 9, 2);

        // === COOKING OILS & CONDIMENTS ===
        f("Mustard Oil", "CONDIMENTS", "1 tbsp (15ml)", 124, 0, 0, 14, 0);
        f("Coconut Oil", "CONDIMENTS", "1 tbsp (15ml)", 120, 0, 0, 14, 0);
        f("Olive Oil", "CONDIMENTS", "1 tbsp (15ml)", 119, 0, 0, 14, 0);
        f("Sunflower Oil", "CONDIMENTS", "1 tbsp (15ml)", 120, 0, 0, 14, 0);
        f("Groundnut Oil", "CONDIMENTS", "1 tbsp (15ml)", 120, 0, 0, 14, 0);
        f("Sugar", "CONDIMENTS", "1 tsp (5g)", 20, 0, 5, 0, 0);
        f("Jaggery / Gur", "CONDIMENTS", "10g", 38, 0.1, 10, 0, 0);
        f("Honey", "CONDIMENTS", "1 tbsp (21g)", 64, 0, 17, 0, 0);
        f("Tomato Ketchup", "CONDIMENTS", "1 tbsp (17g)", 17, 0.2, 4, 0, 0);
        f("Green Chutney", "CONDIMENTS", "1 tbsp (15g)", 10, 0.5, 1, 0.5, 0.5);
        f("Pickle (Mango)", "CONDIMENTS", "1 tbsp (15g)", 30, 0.3, 3, 2, 0.5);
        f("Raita", "CONDIMENTS", "1 cup (200g)", 90, 4, 6, 5, 1);
        f("Boondi Raita", "CONDIMENTS", "1 cup (200g)", 120, 5, 10, 6, 1);
        f("Papad (Roasted)", "CONDIMENTS", "1 piece (10g)", 35, 2, 5, 0.5, 1);
        f("Papad (Fried)", "CONDIMENTS", "1 piece (10g)", 55, 2, 5, 3, 1);

        // === VEGETABLES (Raw/Cooked) ===
        f("Potato (Boiled)", "VEGETABLES", "1 medium (150g)", 130, 3, 30, 0.2, 2);
        f("Sweet Potato (Boiled)", "VEGETABLES", "1 medium (130g)", 115, 2, 27, 0.1, 4);
        f("Onion (Raw)", "VEGETABLES", "1 medium (110g)", 44, 1.2, 10, 0.1, 1.7);
        f("Tomato", "VEGETABLES", "1 medium (120g)", 22, 1, 5, 0.2, 1.5);
        f("Cucumber", "VEGETABLES", "1 cup sliced (120g)", 16, 0.7, 3.6, 0.1, 0.5);
        f("Carrot", "VEGETABLES", "1 medium (60g)", 25, 0.6, 6, 0.1, 1.7);
        f("Spinach (Cooked)", "VEGETABLES", "1 cup (180g)", 41, 5, 7, 0.5, 4);
        f("Broccoli (Cooked)", "VEGETABLES", "1 cup (156g)", 55, 4, 11, 0.6, 5);
        f("Cauliflower (Cooked)", "VEGETABLES", "1 cup (124g)", 29, 2, 5, 0.3, 2.9);
        f("Cabbage (Cooked)", "VEGETABLES", "1 cup (150g)", 35, 2, 8, 0.1, 3);
        f("Green Beans (Cooked)", "VEGETABLES", "1 cup (125g)", 44, 2.4, 10, 0.4, 4);
        f("Green Peas", "VEGETABLES", "1 cup (160g)", 134, 9, 25, 0.4, 9);
        f("Corn (Boiled)", "VEGETABLES", "1 ear (100g)", 96, 3.4, 21, 1.5, 2.4);
        f("Mushroom (Cooked)", "VEGETABLES", "1 cup (156g)", 44, 3, 8, 0.8, 3);
        f("Beetroot (Cooked)", "VEGETABLES", "1 cup (170g)", 75, 3, 17, 0.3, 3.4);
        f("Capsicum / Bell Pepper", "VEGETABLES", "1 medium (120g)", 24, 1, 5, 0.2, 1.7);
        f("Bitter Gourd / Karela", "VEGETABLES", "1 cup (100g)", 20, 1, 4, 0.2, 2.8);
        f("Bottle Gourd / Lauki", "VEGETABLES", "1 cup (120g)", 18, 0.7, 4, 0.1, 0.5);
        f("Ridge Gourd / Turai", "VEGETABLES", "1 cup (120g)", 22, 1.2, 4, 0.2, 0.5);
        f("Drumstick / Moringa", "VEGETABLES", "100g", 37, 2, 8.5, 0.2, 3.2);
        f("Lady Finger / Okra", "VEGETABLES", "1 cup (100g)", 33, 2, 7, 0.2, 3.2);
        f("Jackfruit (Raw/Cooked)", "VEGETABLES", "1 cup (100g)", 95, 1.7, 23, 0.6, 1.5);

        // === BREAKFAST ITEMS ===
        f("Aloo Puri", "BREAKFAST", "2 puri + aloo (200g)", 400, 8, 42, 22, 3);
        f("Poori Bhaji", "BREAKFAST", "2 puri + sabzi", 380, 7, 40, 20, 3);
        f("Bread Butter Jam", "BREAKFAST", "2 slices", 250, 4, 36, 10, 1);
        f("Bread Omelette", "BREAKFAST", "2 slices + 2 eggs", 350, 18, 26, 20, 1);
        f("Masala Omelette", "BREAKFAST", "2 eggs", 220, 14, 3, 16, 0.5);
        f("Stuffed Paratha", "BREAKFAST", "1 piece (100g)", 250, 6, 30, 12, 2);
        f("Paratha with Curd", "BREAKFAST", "1 paratha + curd", 280, 8, 30, 14, 2);
        f("Chilla (Besan)", "BREAKFAST", "1 piece (80g)", 160, 6, 14, 9, 2);
        f("Moong Dal Chilla", "BREAKFAST", "1 piece (80g)", 130, 8, 14, 5, 2);
        f("Sabudana Khichdi", "BREAKFAST", "1 cup (200g)", 250, 3, 38, 10, 1);
    }

    private void f(String name, String category, String serving, double cal, double pro, double carb, double fat,
            double fiber) {
        foodRepository.save(Food.builder()
                .name(name).category(category).servingSize(serving)
                .calories(cal).protein(pro).carbs(carb).fat(fat).fiber(fiber)
                .source("SYSTEM").isVerified(true).build());
    }
}

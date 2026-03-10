# RepForge

A full-stack fitness tracking platform combining workout logging and nutrition tracking with AI-powered features.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.4, Spring Security, JWT, H2/PostgreSQL
- **Frontend:** Angular 17, Chart.js
- **AI:** Google Gemini 2.0 Flash Vision API for food image macro estimation

## Features

### Workout Tracker
- Log workouts with exercises, sets, reps, and weight
- Exercise library with 100+ exercises across 8 muscle groups
- Automatic personal record detection (max weight and estimated 1RM)
- Workout streaks and gamification
- Custom exercise creation

### Nutrition Tracker
- 500+ Indian food database across 15 categories
- Food search and meal logging (Breakfast, Lunch, Dinner, Snacks)
- Daily macro progress tracking (calories, protein, carbs, fat)
- AI food image scanner using Gemini Vision API
- Custom food creation

### Analytics
- Dashboard with key stats (total workouts, streak, PRs, volume)
- Strength progress charts with estimated 1RM tracking
- Muscle group frequency analysis
- Weekly nutrition charts
- Smart workout recommendations based on training gaps

### Profile
- Editable fitness profile (height, weight, age, gender, goal)
- Customizable macro goals with smart recommendations
- Streak and achievement tracking

## How to Run

### Backend (port 8081)
```bash
cd backend
mvn spring-boot:run
```
Uses H2 in-memory database by default. Auto-seeds 100+ exercises and 500+ foods on first startup.

### Frontend (port 4200)
```bash
cd frontend
npm install
npx ng serve
```

## API Endpoints

| Module     | Endpoints                                                        |
|------------|------------------------------------------------------------------|
| Auth       | POST /api/auth/register, POST /api/auth/login, GET /api/auth/me |
| Exercises  | GET /api/exercises, GET /api/exercises/search                    |
| Workouts   | POST /api/workouts, GET /api/workouts/history                    |
| Foods      | GET /api/foods/search, POST /api/foods/analyze-image             |
| Meals      | POST /api/foods/meals, GET /api/foods/daily                      |
| Analytics  | GET /api/analytics/dashboard, GET /api/analytics/strength/{id}   |

## Project Structure

```
repforge/
├── backend/                  # Spring Boot API
│   └── src/main/java/com/repforge/
│       ├── ai/               # Gemini Vision AI service
│       ├── config/            # Security, CORS, data seeder
│       ├── controller/        # REST controllers
│       ├── dto/               # Request/response objects
│       ├── model/             # JPA entities
│       ├── repository/        # Data access layer
│       ├── security/          # JWT auth filter and utilities
│       └── service/           # Business logic
└── frontend/                 # Angular 17 app
    └── src/app/
        ├── guards/            # Auth guard
        ├── pages/             # Page components
        └── services/          # API service
```

import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
    { path: 'login', loadComponent: () => import('./pages/login/login.component').then(m => m.LoginComponent) },
    { path: 'register', loadComponent: () => import('./pages/register/register.component').then(m => m.RegisterComponent) },
    {
        path: '', canActivate: [authGuard], children: [
            { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
            { path: 'dashboard', loadComponent: () => import('./pages/dashboard/dashboard.component').then(m => m.DashboardComponent) },
            { path: 'workout', loadComponent: () => import('./pages/workout/workout.component').then(m => m.WorkoutComponent) },
            { path: 'history', loadComponent: () => import('./pages/history/history.component').then(m => m.HistoryComponent) },
            { path: 'exercises', loadComponent: () => import('./pages/exercises/exercises.component').then(m => m.ExercisesComponent) },
            { path: 'nutrition', loadComponent: () => import('./pages/nutrition/nutrition.component').then(m => m.NutritionComponent) },
            { path: 'progress', loadComponent: () => import('./pages/progress/progress.component').then(m => m.ProgressComponent) },
            { path: 'profile', loadComponent: () => import('./pages/profile/profile.component').then(m => m.ProfileComponent) },
        ]
    },
    { path: '**', redirectTo: 'dashboard' }
];

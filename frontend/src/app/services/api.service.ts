import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, BehaviorSubject, tap } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private baseUrl = 'http://localhost:8081/api';
  private tokenKey = 'repforge_token';
  private userKey = 'repforge_user';
  public isLoggedIn$ = new BehaviorSubject<boolean>(!!localStorage.getItem('repforge_token'));
  public user$ = new BehaviorSubject<any>(JSON.parse(localStorage.getItem('repforge_user') || 'null'));

  constructor(private http: HttpClient) { }

  private headers(): HttpHeaders {
    const token = localStorage.getItem(this.tokenKey);
    return new HttpHeaders({ 'Authorization': `Bearer ${token}`, 'Content-Type': 'application/json' });
  }

  // Auth
  register(data: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/auth/register`, data).pipe(tap((r: any) => this.setAuth(r)));
  }
  login(data: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/auth/login`, data).pipe(tap((r: any) => this.setAuth(r)));
  }
  getProfile(): Observable<any> { return this.http.get(`${this.baseUrl}/auth/me`, { headers: this.headers() }); }
  updateProfile(data: any) { return this.http.put(`${this.baseUrl}/auth/profile`, data, { headers: this.headers() }); }
  updateGoals(data: any) { return this.http.put(`${this.baseUrl}/auth/goals`, data, { headers: this.headers() }); }
  private setAuth(r: any) {
    localStorage.setItem(this.tokenKey, r.token);
    localStorage.setItem(this.userKey, JSON.stringify(r));
    this.isLoggedIn$.next(true); this.user$.next(r);
  }
  logout() {
    localStorage.removeItem(this.tokenKey); localStorage.removeItem(this.userKey);
    this.isLoggedIn$.next(false); this.user$.next(null);
  }

  // Exercises
  getExercises(): Observable<any> { return this.http.get(`${this.baseUrl}/exercises`, { headers: this.headers() }); }
  searchExercises(q: string): Observable<any> { return this.http.get(`${this.baseUrl}/exercises/search?q=${q}`, { headers: this.headers() }); }
  getCategories(): Observable<any> { return this.http.get(`${this.baseUrl}/exercises/categories`, { headers: this.headers() }); }
  getExercisesByCategory(cat: string): Observable<any> { return this.http.get(`${this.baseUrl}/exercises/category/${cat}`, { headers: this.headers() }); }
  createExercise(data: any) { return this.http.post(`${this.baseUrl}/exercises/custom`, data, { headers: this.headers() }); }

  // Workouts
  createWorkout(data: any) { return this.http.post(`${this.baseUrl}/workouts`, data, { headers: this.headers() }); }
  getWorkoutHistory(): Observable<any> { return this.http.get(`${this.baseUrl}/workouts/history`, { headers: this.headers() }); }
  getWorkoutsByDate(date: string): Observable<any> { return this.http.get(`${this.baseUrl}/workouts/date/${date}`, { headers: this.headers() }); }
  getCalendar(year: number, month: number): Observable<any> { return this.http.get(`${this.baseUrl}/workouts/calendar?year=${year}&month=${month}`, { headers: this.headers() }); }
  deleteWorkout(id: number) { return this.http.delete(`${this.baseUrl}/workouts/${id}`, { headers: this.headers() }); }
  getTemplates(): Observable<any> { return this.http.get(`${this.baseUrl}/workouts/templates`, { headers: this.headers() }); }
  createTemplate(data: any) { return this.http.post(`${this.baseUrl}/workouts/templates`, data, { headers: this.headers() }); }

  // Foods
  searchFoods(q: string): Observable<any> { return this.http.get(`${this.baseUrl}/foods/search?q=${q}`, { headers: this.headers() }); }
  getFoodCategories(): Observable<any> { return this.http.get(`${this.baseUrl}/foods/categories`, { headers: this.headers() }); }
  createFood(data: any) { return this.http.post(`${this.baseUrl}/foods/custom`, data, { headers: this.headers() }); }
  analyzeImage(file: File): Observable<any> {
    const fd = new FormData(); fd.append('image', file);
    const token = localStorage.getItem(this.tokenKey);
    return this.http.post(`${this.baseUrl}/foods/analyze-image`, fd, { headers: new HttpHeaders({ 'Authorization': `Bearer ${token}` }) });
  }

  // Meals
  logMeal(data: any) { return this.http.post(`${this.baseUrl}/foods/meals`, data, { headers: this.headers() }); }
  getDailySummary(date?: string): Observable<any> {
    const q = date ? `?date=${date}` : '';
    return this.http.get(`${this.baseUrl}/foods/daily${q}`, { headers: this.headers() });
  }
  deleteMeal(id: number) { return this.http.delete(`${this.baseUrl}/foods/meals/${id}`, { headers: this.headers() }); }

  // Analytics
  getDashboard(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/dashboard`, { headers: this.headers() }); }
  getStrengthProgress(exerciseId: number): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/strength/${exerciseId}`, { headers: this.headers() }); }
  getMuscleGroups(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/muscle-groups`, { headers: this.headers() }); }
  getWeeklyNutrition(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/weekly-nutrition`, { headers: this.headers() }); }
  getRecommendations(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/recommendations`, { headers: this.headers() }); }
  getPRs(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/prs`, { headers: this.headers() }); }
  getBodyMeasurements(): Observable<any> { return this.http.get(`${this.baseUrl}/analytics/body-measurements`, { headers: this.headers() }); }
  logBodyMeasurement(data: any) { return this.http.post(`${this.baseUrl}/analytics/body-measurements`, data, { headers: this.headers() }); }
}

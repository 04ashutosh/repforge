import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-nutrition',
    standalone: true,
    imports: [CommonModule, FormsModule],
    template: `
    <div class="animate-fade">
      <div class="page-header flex-between">
        <div><h1 class="page-title">Food Tracker</h1><p class="page-subtitle">Track your calories and macros</p></div>
        <div style="display:flex;gap:8px">
          <button class="btn btn-secondary" (click)="showCreateFood=true">+ Custom Food</button>
          <button class="btn btn-green" (click)="showAI=true">📸 AI Scan</button>
        </div>
      </div>

      <!-- Macro Summary -->
      <div class="stat-grid mb-16">
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(108,92,231,0.15)">🔥</div>
          <div class="stat-value">{{Math.round(summary?.totalCalories || 0)}}</div>
          <div class="stat-label">/ {{summary?.calorieGoal || 2200}} kcal</div>
          <div class="progress-bar mt-16"><div class="progress-fill" [style.width.%]="macroPercent('cal')" style="background:var(--gradient-primary)"></div></div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(0,184,148,0.15)">🥩</div>
          <div class="stat-value">{{Math.round(summary?.totalProtein || 0)}}g</div>
          <div class="stat-label">/ {{summary?.proteinGoal || 160}}g Protein</div>
          <div class="progress-bar mt-16"><div class="progress-fill" [style.width.%]="macroPercent('pro')" style="background:var(--gradient-green)"></div></div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(0,210,211,0.15)">🍚</div>
          <div class="stat-value">{{Math.round(summary?.totalCarbs || 0)}}g</div>
          <div class="stat-label">/ {{summary?.carbsGoal || 200}}g Carbs</div>
          <div class="progress-bar mt-16"><div class="progress-fill" [style.width.%]="macroPercent('carb')" style="background:linear-gradient(135deg,#0984e3,#00d2d3)"></div></div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(253,150,68,0.15)">🧈</div>
          <div class="stat-value">{{Math.round(summary?.totalFat || 0)}}g</div>
          <div class="stat-label">/ {{summary?.fatGoal || 70}}g Fat</div>
          <div class="progress-bar mt-16"><div class="progress-fill" [style.width.%]="macroPercent('fat')" style="background:var(--gradient-orange)"></div></div>
        </div>
      </div>

      <!-- Log Meal -->
      <div class="card mb-16">
        <div class="card-header"><span class="card-title">Log a Meal</span></div>
        <div class="grid-2" style="gap:12px;margin-bottom:12px">
          <select class="form-select" [(ngModel)]="mealType">
            <option value="BREAKFAST">🌅 Breakfast</option><option value="LUNCH">☀️ Lunch</option>
            <option value="DINNER">🌙 Dinner</option><option value="SNACKS">🍿 Snacks</option>
          </select>
          <input class="form-input" [(ngModel)]="foodSearch" (input)="searchFoods()" placeholder="🔍 Search foods (biryani, paneer...)">
        </div>
        <div *ngIf="foodResults.length" style="max-height:300px;overflow-y:auto">
          <div *ngFor="let f of foodResults" class="flex-between" style="padding:10px;border-bottom:1px solid var(--border-color);cursor:pointer" (click)="addFoodToMeal(f)">
            <div>
              <div style="font-weight:600;font-size:14px">{{f.name}}</div>
              <div style="font-size:12px;color:var(--text-secondary)">{{f.servingSize}} · {{f.category}}</div>
            </div>
            <div style="text-align:right">
              <div style="font-weight:700;color:var(--accent-primary)">{{f.calories}} kcal</div>
              <div style="font-size:11px;color:var(--text-muted)">P:{{f.protein}}g C:{{f.carbs}}g F:{{f.fat}}g</div>
            </div>
          </div>
        </div>
        <!-- Selected foods -->
        <div *ngIf="selectedFoods.length" class="mt-16">
          <div class="flex-between" style="margin-bottom:8px"><span style="font-weight:600">Selected Foods</span>
            <button class="btn btn-sm btn-green" (click)="logMeal()">✅ Log Meal</button></div>
          <div *ngFor="let sf of selectedFoods; let i=index" class="flex-between" style="padding:8px;background:var(--bg-input);border-radius:8px;margin-bottom:6px">
            <span>{{sf.food.name}} (×{{sf.qty}})</span>
            <div style="display:flex;gap:8px;align-items:center">
              <input type="number" class="form-input" [(ngModel)]="sf.qty" style="width:60px;padding:4px 8px" min="0.5" step="0.5">
              <button class="btn btn-sm btn-secondary" (click)="selectedFoods.splice(i,1)">✕</button>
            </div>
          </div>
        </div>
      </div>

      <!-- Today's Meals -->
      <div *ngFor="let meal of summary?.meals || []" class="card mb-16">
        <div class="card-header">
          <span class="card-title">{{mealIcon(meal.mealType)}} {{meal.mealType}}</span>
          <span style="font-weight:700;color:var(--accent-primary)">{{Math.round(meal.calories)}} kcal</span>
        </div>
        <div *ngFor="let item of meal.items" class="flex-between" style="padding:6px 0;border-bottom:1px solid rgba(42,42,64,0.3)">
          <span style="font-size:14px">{{item.foodName}} <span style="color:var(--text-muted)">(×{{item.servingQuantity}})</span></span>
          <span style="font-size:13px;color:var(--text-secondary)">{{Math.round(item.calories)}} kcal</span>
        </div>
      </div>

      <!-- AI Modal -->
      <div class="modal-overlay" *ngIf="showAI" (click)="showAI=false">
        <div class="modal animate-fade" (click)="$event.stopPropagation()">
          <h2 class="modal-title">📸 AI Food Scanner</h2>
          <p style="color:var(--text-secondary);margin-bottom:16px">Upload a food photo and our AI (Gemini) will estimate the macros</p>
          <div class="image-upload" (click)="fileInput.click()">
            <input #fileInput type="file" accept="image/*" (change)="onImageSelected($event)" style="display:none">
            <div class="icon">📷</div>
            <p>Click to upload a food image</p>
          </div>
          <div *ngIf="analyzingImage" style="text-align:center;padding:20px">
            <p style="color:var(--accent-primary)">🤖 Analyzing image with Gemini AI...</p>
          </div>
          <div *ngIf="aiResult" class="card mt-16" style="background:var(--bg-input)">
            <div style="font-weight:700;font-size:18px;margin-bottom:12px">{{aiResult.food}}</div>
            <div class="stat-grid" style="grid-template-columns:repeat(2,1fr);gap:8px">
              <div><span class="badge badge-purple">🔥 {{aiResult.calories}} kcal</span></div>
              <div><span class="badge badge-green">🥩 P: {{aiResult.protein}}g</span></div>
              <div><span class="badge badge-blue">🍚 C: {{aiResult.carbs}}g</span></div>
              <div><span class="badge badge-orange">🧈 F: {{aiResult.fat}}g</span></div>
            </div>
            <p style="font-size:12px;color:var(--text-muted);margin-top:8px">Serving: {{aiResult.serving}}</p>
          </div>
        </div>
      </div>

      <!-- Create Food Modal -->
      <div class="modal-overlay" *ngIf="showCreateFood" (click)="showCreateFood=false">
        <div class="modal animate-fade" (click)="$event.stopPropagation()">
          <h2 class="modal-title">Create Custom Food</h2>
          <div class="form-group"><label class="form-label">Food Name</label>
            <input class="form-input" [(ngModel)]="newFood.name" placeholder="e.g., Homemade Paneer Sandwich"></div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Calories</label>
              <input class="form-input" type="number" [(ngModel)]="newFood.calories" placeholder="0"></div>
            <div class="form-group"><label class="form-label">Protein (g)</label>
              <input class="form-input" type="number" [(ngModel)]="newFood.protein" placeholder="0"></div>
          </div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Carbs (g)</label>
              <input class="form-input" type="number" [(ngModel)]="newFood.carbs" placeholder="0"></div>
            <div class="form-group"><label class="form-label">Fat (g)</label>
              <input class="form-input" type="number" [(ngModel)]="newFood.fat" placeholder="0"></div>
          </div>
          <div class="form-group"><label class="form-label">Serving Size</label>
            <input class="form-input" [(ngModel)]="newFood.servingSize" placeholder="e.g., 100g, 1 cup"></div>
          <button class="btn btn-primary" (click)="createFood()" style="width:100%">Create Food</button>
        </div>
      </div>
    </div>
  `
})
export class NutritionComponent implements OnInit {
    Math = Math;
    summary: any = null; mealType = 'LUNCH'; foodSearch = '';
    foodResults: any[] = []; selectedFoods: any[] = [];
    showAI = false; showCreateFood = false;
    analyzingImage = false; aiResult: any = null;
    newFood: any = { name: '', calories: 0, protein: 0, carbs: 0, fat: 0, servingSize: '100g' };

    constructor(private api: ApiService) { }

    ngOnInit() { this.loadSummary(); }
    loadSummary() { this.api.getDailySummary().subscribe(s => this.summary = s); }

    macroPercent(type: string) {
        if (!this.summary) return 0;
        const map: any = { cal: [this.summary.totalCalories, this.summary.calorieGoal], pro: [this.summary.totalProtein, this.summary.proteinGoal], carb: [this.summary.totalCarbs, this.summary.carbsGoal], fat: [this.summary.totalFat, this.summary.fatGoal] };
        const [val, goal] = map[type]; return Math.min(100, Math.round((val / (goal || 1)) * 100));
    }

    searchFoods() {
        if (this.foodSearch.length < 2) { this.foodResults = []; return; }
        this.api.searchFoods(this.foodSearch).subscribe(r => this.foodResults = r);
    }

    addFoodToMeal(food: any) { this.selectedFoods.push({ food, qty: 1 }); this.foodResults = []; this.foodSearch = ''; }

    logMeal() {
        this.api.logMeal({
            mealType: this.mealType,
            items: this.selectedFoods.map(sf => ({ foodId: sf.food.id, servingQuantity: sf.qty }))
        }).subscribe(() => { this.selectedFoods = []; this.loadSummary(); });
    }

    onImageSelected(event: any) {
        const file = event.target.files[0];
        if (!file) return;
        this.analyzingImage = true; this.aiResult = null;
        this.api.analyzeImage(file).subscribe({
            next: (r) => { this.aiResult = r; this.analyzingImage = false; },
            error: () => { this.analyzingImage = false; }
        });
    }

    createFood() {
        this.api.createFood(this.newFood).subscribe(() => {
            this.showCreateFood = false; this.newFood = { name: '', calories: 0, protein: 0, carbs: 0, fat: 0, servingSize: '100g' };
        });
    }

    mealIcon(type: string) { return { BREAKFAST: '🌅', LUNCH: '☀️', DINNER: '🌙', SNACKS: '🍿' }[type] || '🍽️'; }
}

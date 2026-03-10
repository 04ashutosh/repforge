import { Component, OnInit, ElementRef, ViewChild, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { Chart, registerables } from 'chart.js';
Chart.register(...registerables);

@Component({
    selector: 'app-dashboard',
    standalone: true,
    imports: [CommonModule, RouterModule],
    template: `
    <div class="animate-fade">
      <div class="page-header flex-between">
        <div>
          <h1 class="page-title">Dashboard</h1>
          <p class="page-subtitle">Welcome back, {{user?.name || 'Athlete'}} 💪</p>
        </div>
        <a routerLink="/workout" class="btn btn-primary">🏋️ Start Workout</a>
      </div>

      <!-- Stats Grid -->
      <div class="stat-grid mb-16">
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(108,92,231,0.15)">🏋️</div>
          <div class="stat-value">{{stats?.totalWorkouts || 0}}</div>
          <div class="stat-label">Total Workouts</div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(0,184,148,0.15)">🔥</div>
          <div class="stat-value">{{stats?.currentStreak || 0}}</div>
          <div class="stat-label">Day Streak</div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(253,150,68,0.15)">🏆</div>
          <div class="stat-value">{{stats?.prsThisMonth || 0}}</div>
          <div class="stat-label">PRs This Month</div>
        </div>
        <div class="card stat-card">
          <div class="stat-icon" style="background:rgba(0,210,211,0.15)">⚡</div>
          <div class="stat-value">{{formatWeight(stats?.totalWeightLifted)}}</div>
          <div class="stat-label">Weight Lifted (30d)</div>
        </div>
      </div>

      <div class="grid-2">
        <!-- Calorie Progress -->
        <div class="card">
          <div class="card-header"><span class="card-title">Today's Calories</span>
            <span class="badge badge-green">{{caloriePercent()}}%</span></div>
          <div class="flex-center" style="flex-direction:column;gap:16px">
            <div class="progress-ring">
              <svg width="160" height="160">
                <circle class="ring-bg" cx="80" cy="80" r="70" stroke-width="10"/>
                <circle class="ring-fill" cx="80" cy="80" r="70" stroke-width="10"
                  [attr.stroke]="'url(#calGrad)'"
                  [attr.stroke-dasharray]="440" [attr.stroke-dashoffset]="440 - (440 * Math.min(caloriePercent(), 100) / 100)"/>
                <defs><linearGradient id="calGrad" x1="0%" y1="0%" x2="100%" y2="100%">
                  <stop offset="0%" stop-color="#6c5ce7"/><stop offset="100%" stop-color="#00d2d3"/>
                </linearGradient></defs>
              </svg>
              <div class="ring-text">
                <div style="font-size:24px;font-weight:800">{{Math.round(stats?.todayCalories || 0)}}</div>
                <div style="font-size:11px;color:var(--text-secondary)">of {{stats?.calorieGoal || 2200}}</div>
              </div>
            </div>
            <div style="width:100%">
              <div class="flex-between mb-16" style="margin-bottom:8px">
                <span style="font-size:13px;color:var(--text-secondary)">Protein</span>
                <span style="font-size:13px;font-weight:600">{{Math.round(stats?.todayProtein || 0)}}g / {{stats?.proteinGoal || 160}}g</span>
              </div>
              <div class="progress-bar"><div class="progress-fill" [style.width.%]="proteinPercent()" style="background:var(--gradient-green)"></div></div>
            </div>
          </div>
        </div>

        <!-- Weekly Nutrition Chart -->
        <div class="card">
          <div class="card-header"><span class="card-title">Weekly Nutrition</span></div>
          <canvas #weeklyChart width="400" height="200"></canvas>
        </div>
      </div>

      <!-- Recommendations -->
      <div class="card mt-24" *ngIf="recommendations.length > 0">
        <div class="card-header"><span class="card-title">🧠 Smart Recommendations</span></div>
        <div style="display:flex;gap:12px;flex-wrap:wrap">
          <div *ngFor="let rec of recommendations" class="card" style="flex:1;min-width:250px;padding:16px">
            <div class="badge badge-orange" style="margin-bottom:8px">{{rec.muscleGroup}}</div>
            <p style="font-size:13px;color:var(--text-secondary);margin-bottom:8px">{{rec.message}}</p>
            <div style="display:flex;gap:4px;flex-wrap:wrap">
              <span *ngFor="let ex of rec.suggestedExercises" class="badge badge-purple" style="font-size:10px">{{ex}}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  `
})
export class DashboardComponent implements OnInit, AfterViewInit {
    @ViewChild('weeklyChart') chartRef!: ElementRef;
    stats: any = {}; user: any; recommendations: any[] = [];
    Math = Math;
    private chart: any;

    constructor(private api: ApiService) {
        this.user = this.api.user$.value;
    }

    ngOnInit() {
        this.api.getDashboard().subscribe(s => this.stats = s);
        this.api.getRecommendations().subscribe(r => this.recommendations = r);
    }

    ngAfterViewInit() {
        this.api.getWeeklyNutrition().subscribe(data => {
            if (data?.dailyData) this.renderChart(data.dailyData);
        });
    }

    caloriePercent() { return Math.round(((this.stats?.todayCalories || 0) / (this.stats?.calorieGoal || 2200)) * 100); }
    proteinPercent() { return Math.min(100, Math.round(((this.stats?.todayProtein || 0) / (this.stats?.proteinGoal || 160)) * 100)); }
    formatWeight(w: number) { return w > 1000 ? (w / 1000).toFixed(1) + 't' : Math.round(w || 0) + 'kg'; }

    renderChart(data: any[]) {
        const ctx = this.chartRef?.nativeElement;
        if (!ctx) return;
        this.chart = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: data.map(d => new Date(d.date).toLocaleDateString('en', { weekday: 'short' })),
                datasets: [
                    { label: 'Calories', data: data.map(d => d.calories), backgroundColor: 'rgba(108,92,231,0.6)', borderRadius: 6 },
                    { label: 'Protein', data: data.map(d => d.protein * 10), backgroundColor: 'rgba(0,184,148,0.6)', borderRadius: 6 },
                ]
            },
            options: {
                responsive: true, maintainAspectRatio: true,
                plugins: { legend: { labels: { color: '#9494b0', font: { family: 'Inter' } } } },
                scales: {
                    x: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } },
                    y: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } }
                }
            }
        });
    }
}

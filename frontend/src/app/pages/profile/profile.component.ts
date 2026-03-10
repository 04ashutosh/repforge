import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-profile', standalone: true, imports: [CommonModule, FormsModule],
    template: `
    <div class="animate-fade">
      <div class="page-header"><h1 class="page-title">Profile & Settings</h1>
        <p class="page-subtitle">Manage your fitness profile and goals</p></div>
      <div class="grid-2">
        <div class="card">
          <div class="card-header"><span class="card-title">👤 Profile</span></div>
          <div class="form-group"><label class="form-label">Name</label>
            <input class="form-input" [(ngModel)]="profile.name"></div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Height (cm)</label>
              <input class="form-input" type="number" [(ngModel)]="profile.height"></div>
            <div class="form-group"><label class="form-label">Weight (kg)</label>
              <input class="form-input" type="number" [(ngModel)]="profile.weight"></div>
          </div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Age</label>
              <input class="form-input" type="number" [(ngModel)]="profile.age"></div>
            <div class="form-group"><label class="form-label">Gender</label>
              <select class="form-select" [(ngModel)]="profile.gender">
                <option value="MALE">Male</option><option value="FEMALE">Female</option><option value="OTHER">Other</option>
              </select></div>
          </div>
          <div class="form-group"><label class="form-label">Fitness Goal</label>
            <div class="chip-group">
              <span class="chip" [class.active]="profile.fitnessGoal==='BULK'" (click)="profile.fitnessGoal='BULK'">💪 Bulk</span>
              <span class="chip" [class.active]="profile.fitnessGoal==='CUT'" (click)="profile.fitnessGoal='CUT'">🔥 Cut</span>
              <span class="chip" [class.active]="profile.fitnessGoal==='MAINTAIN'" (click)="profile.fitnessGoal='MAINTAIN'">⚖️ Maintain</span>
            </div></div>
          <button class="btn btn-primary" (click)="saveProfile()">💾 Save Profile</button>
          <div *ngIf="msg" class="toast toast-success" style="position:static;margin-top:12px">{{msg}}</div>
        </div>
        <div class="card">
          <div class="card-header"><span class="card-title">🎯 Nutrition Goals</span></div>
          <div class="form-group"><label class="form-label">Daily Calories (kcal)</label>
            <input class="form-input" type="number" [(ngModel)]="goals.dailyCalorieTarget"></div>
          <div class="form-group"><label class="form-label">Protein (g)</label>
            <input class="form-input" type="number" [(ngModel)]="goals.proteinGoal"></div>
          <div class="form-group"><label class="form-label">Carbs (g)</label>
            <input class="form-input" type="number" [(ngModel)]="goals.carbsGoal"></div>
          <div class="form-group"><label class="form-label">Fat (g)</label>
            <input class="form-input" type="number" [(ngModel)]="goals.fatGoal"></div>
          <button class="btn btn-green" (click)="saveGoals()">🎯 Update Goals</button>
          <div class="card mt-16" style="background:var(--bg-input);padding:16px">
            <div style="font-weight:600;margin-bottom:8px">💡 Recommended</div>
            <div style="font-size:13px;color:var(--text-secondary)">
              Protein: {{(1.6*(profile.weight||70)).toFixed(0)}}g (1.6g/kg)<br>
              Calories: {{rec()}} kcal (based on goal)
            </div>
          </div>
        </div>
      </div>
      <div class="card mt-24">
        <div class="card-header"><span class="card-title">🔥 Streaks & Achievements</span></div>
        <div class="stat-grid">
          <div class="card stat-card" style="background:var(--bg-input)">
            <div style="font-size:32px">🔥</div>
            <div class="stat-value">{{streak?.currentStreak||0}}</div>
            <div class="stat-label">Current Streak</div></div>
          <div class="card stat-card" style="background:var(--bg-input)">
            <div style="font-size:32px">🏆</div>
            <div class="stat-value">{{streak?.longestStreak||0}}</div>
            <div class="stat-label">Longest Streak</div></div>
          <div class="card stat-card" style="background:var(--bg-input)">
            <div style="font-size:32px">💪</div>
            <div class="stat-value">{{streak?.totalWorkouts||0}}</div>
            <div class="stat-label">Total Workouts</div></div>
        </div>
      </div>
    </div>`
})
export class ProfileComponent implements OnInit {
    profile: any = {}; goals: any = {}; streak: any = {}; msg = '';
    constructor(private api: ApiService) { }
    ngOnInit() {
        this.api.getProfile().subscribe(p => { this.profile = p; this.goals = { dailyCalorieTarget: p.dailyCalorieTarget, proteinGoal: p.proteinGoal, carbsGoal: p.carbsGoal, fatGoal: p.fatGoal }; });
        this.api.getDashboard().subscribe(d => this.streak = { currentStreak: d.currentStreak, longestStreak: d.longestStreak, totalWorkouts: d.totalWorkouts });
    }
    saveProfile() { this.api.updateProfile(this.profile).subscribe(() => { this.msg = 'Profile saved!'; setTimeout(() => this.msg = '', 3000); }); }
    saveGoals() { this.api.updateGoals(this.goals).subscribe(() => { this.msg = 'Goals updated!'; setTimeout(() => this.msg = '', 3000); }); }
    rec() { const w = this.profile.weight || 70; const g = this.profile.fitnessGoal; return g === 'BULK' ? Math.round(w * 35) : g === 'CUT' ? Math.round(w * 25) : Math.round(w * 30); }
}

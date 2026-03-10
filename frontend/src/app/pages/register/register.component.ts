import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-register',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterModule],
    template: `
    <div class="auth-page">
      <div class="card auth-card card-glass animate-fade" style="max-width:480px">
        <div class="auth-logo">
          <div class="logo-icon">🔨</div>
          <h1>Join RepForge</h1>
          <p>Start your fitness journey today</p>
        </div>
        <form class="auth-form" (ngSubmit)="register()">
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Full Name</label>
              <input class="form-input" [(ngModel)]="data.name" name="name" placeholder="John Doe" required></div>
            <div class="form-group"><label class="form-label">Email</label>
              <input class="form-input" type="email" [(ngModel)]="data.email" name="email" placeholder="john@example.com" required></div>
          </div>
          <div class="form-group"><label class="form-label">Password</label>
            <input class="form-input" type="password" [(ngModel)]="data.password" name="password" placeholder="••••••••" required></div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Height (cm)</label>
              <input class="form-input" type="number" [(ngModel)]="data.height" name="height" placeholder="175"></div>
            <div class="form-group"><label class="form-label">Weight (kg)</label>
              <input class="form-input" type="number" [(ngModel)]="data.weight" name="weight" placeholder="70"></div>
          </div>
          <div class="grid-2" style="gap:12px">
            <div class="form-group"><label class="form-label">Age</label>
              <input class="form-input" type="number" [(ngModel)]="data.age" name="age" placeholder="25"></div>
            <div class="form-group"><label class="form-label">Gender</label>
              <select class="form-select" [(ngModel)]="data.gender" name="gender">
                <option value="MALE">Male</option><option value="FEMALE">Female</option><option value="OTHER">Other</option>
              </select></div>
          </div>
          <div class="form-group"><label class="form-label">Fitness Goal</label>
            <div class="chip-group">
              <span class="chip" [class.active]="data.fitnessGoal==='BULK'" (click)="data.fitnessGoal='BULK'">💪 Bulk</span>
              <span class="chip" [class.active]="data.fitnessGoal==='CUT'" (click)="data.fitnessGoal='CUT'">🔥 Cut</span>
              <span class="chip" [class.active]="data.fitnessGoal==='MAINTAIN'" (click)="data.fitnessGoal='MAINTAIN'">⚖️ Maintain</span>
            </div>
          </div>
          <div *ngIf="error" style="color:var(--accent-red);font-size:13px;margin-bottom:12px">{{error}}</div>
          <button class="btn btn-primary" type="submit" [disabled]="loading">
            {{loading ? '⏳ Creating account...' : '🚀 Create Account'}}
          </button>
        </form>
        <div class="auth-footer">Already have an account? <a routerLink="/login">Sign in</a></div>
      </div>
    </div>
  `
})
export class RegisterComponent {
    data: any = { name: '', email: '', password: '', height: null, weight: null, age: null, gender: 'MALE', fitnessGoal: 'MAINTAIN' };
    error = ''; loading = false;
    constructor(private api: ApiService, private router: Router) { }
    register() {
        this.loading = true; this.error = '';
        this.api.register(this.data).subscribe({
            next: () => { this.router.navigate(['/dashboard']); },
            error: (e) => { this.error = e.error?.error || 'Registration failed'; this.loading = false; }
        });
    }
}

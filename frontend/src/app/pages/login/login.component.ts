import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-login',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterModule],
    template: `
    <div class="auth-page">
      <div class="card auth-card card-glass animate-fade">
        <div class="auth-logo">
          <div class="logo-icon">🔨</div>
          <h1>RepForge</h1>
          <p>Forge your body, track your gains</p>
        </div>
        <form class="auth-form" (ngSubmit)="login()">
          <div class="form-group">
            <label class="form-label">Email</label>
            <input class="form-input" type="email" [(ngModel)]="email" name="email" placeholder="john@example.com" required>
          </div>
          <div class="form-group">
            <label class="form-label">Password</label>
            <input class="form-input" type="password" [(ngModel)]="password" name="password" placeholder="••••••••" required>
          </div>
          <div *ngIf="error" style="color:var(--accent-red);font-size:13px;margin-bottom:12px">{{error}}</div>
          <button class="btn btn-primary" type="submit" [disabled]="loading">
            {{loading ? '⏳ Signing in...' : '🚀 Sign In'}}
          </button>
        </form>
        <div class="auth-footer">
          Don't have an account? <a routerLink="/register">Create one</a>
        </div>
      </div>
    </div>
  `
})
export class LoginComponent {
    email = ''; password = ''; error = ''; loading = false;
    constructor(private api: ApiService, private router: Router) { }
    login() {
        this.loading = true; this.error = '';
        this.api.login({ email: this.email, password: this.password }).subscribe({
            next: () => { this.router.navigate(['/dashboard']); },
            error: (e) => { this.error = e.error?.error || 'Login failed'; this.loading = false; }
        });
    }
}

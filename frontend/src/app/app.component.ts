import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ApiService } from './services/api.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterModule],
  template: `
    <div class="app-container" *ngIf="api.isLoggedIn$ | async; else authView">
      <aside class="sidebar">
        <div class="sidebar-logo">
          <span class="logo-icon">🔨</span>
          <h1>RepForge</h1>
        </div>
        <nav class="nav-section">
          <div class="nav-section-title">Main</div>
          <a class="nav-item" routerLink="/dashboard" routerLinkActive="active"><span class="icon">📊</span> Dashboard</a>
          <a class="nav-item" routerLink="/workout" routerLinkActive="active"><span class="icon">🏋️</span> Log Workout</a>
          <a class="nav-item" routerLink="/history" routerLinkActive="active"><span class="icon">📅</span> History</a>
          <a class="nav-item" routerLink="/exercises" routerLinkActive="active"><span class="icon">💪</span> Exercises</a>
        </nav>
        <nav class="nav-section">
          <div class="nav-section-title">Nutrition</div>
          <a class="nav-item" routerLink="/nutrition" routerLinkActive="active"><span class="icon">🍽️</span> Food Tracker</a>
        </nav>
        <nav class="nav-section">
          <div class="nav-section-title">Analytics</div>
          <a class="nav-item" routerLink="/progress" routerLinkActive="active"><span class="icon">📈</span> Progress</a>
        </nav>
        <div style="flex:1"></div>
        <nav class="nav-section">
          <a class="nav-item" routerLink="/profile" routerLinkActive="active"><span class="icon">⚙️</span> Profile</a>
          <a class="nav-item" (click)="logout()" style="cursor:pointer"><span class="icon">🚪</span> Logout</a>
        </nav>
      </aside>
      <main class="main-content animate-fade">
        <router-outlet></router-outlet>
      </main>
    </div>
    <ng-template #authView>
      <router-outlet></router-outlet>
    </ng-template>
  `
})
export class AppComponent {
  constructor(public api: ApiService) { }
  logout() { this.api.logout(); window.location.href = '/login'; }
}

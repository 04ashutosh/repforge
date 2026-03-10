import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-history',
    standalone: true,
    imports: [CommonModule],
    template: `
    <div class="animate-fade">
      <div class="page-header"><h1 class="page-title">Workout History</h1><p class="page-subtitle">Your past workouts and personal records</p></div>

      <div *ngFor="let w of workouts" class="card mb-16 animate-slide">
        <div class="card-header">
          <div>
            <span class="card-title">{{w.name || 'Workout'}}</span>
            <span class="card-subtitle" style="margin-left:12px">{{w.date | date:'EEEE, MMM d, y'}}</span>
          </div>
          <button class="btn btn-sm btn-secondary" (click)="deleteWorkout(w.id)">🗑️</button>
        </div>
        <div *ngFor="let ex of w.exercises" style="margin-bottom:12px">
          <div class="flex-between" style="margin-bottom:6px">
            <span style="font-weight:600">{{ex.exerciseName}}</span>
            <span class="badge badge-purple">{{ex.category}}</span>
          </div>
          <div style="display:flex;gap:8px;flex-wrap:wrap">
            <div *ngFor="let s of ex.sets" class="badge" [class]="s.isPr ? 'badge-orange' : 'badge-blue'" style="font-size:12px;text-transform:none">
              {{s.weight}}kg × {{s.reps}} <span *ngIf="s.isPr">🏆 PR!</span>
            </div>
          </div>
        </div>
      </div>

      <div *ngIf="!workouts.length" class="card empty-state">
        <div class="icon">📅</div><h3>No workout history</h3><p>Start logging workouts to see your history here</p>
      </div>
    </div>
  `
})
export class HistoryComponent implements OnInit {
    workouts: any[] = [];
    constructor(private api: ApiService) { }
    ngOnInit() { this.load(); }
    load() { this.api.getWorkoutHistory().subscribe(w => this.workouts = w); }
    deleteWorkout(id: number) { this.api.deleteWorkout(id).subscribe(() => this.load()); }
}

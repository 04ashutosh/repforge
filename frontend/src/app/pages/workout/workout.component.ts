import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-workout',
    standalone: true,
    imports: [CommonModule, FormsModule],
    template: `
    <div class="animate-fade">
      <div class="page-header flex-between">
        <div><h1 class="page-title">Log Workout</h1><p class="page-subtitle">Track your sets, reps, and weights</p></div>
        <button class="btn btn-primary" (click)="saveWorkout()" [disabled]="saving">{{saving ? '⏳ Saving...' : '💾 Save Workout'}}</button>
      </div>

      <div class="grid-2" style="gap:12px;margin-bottom:20px">
        <div class="form-group"><label class="form-label">Workout Name</label>
          <input class="form-input" [(ngModel)]="workoutName" placeholder="e.g., Push Day, Leg Day"></div>
        <div class="form-group"><label class="form-label">Date</label>
          <input class="form-input" type="date" [(ngModel)]="workoutDate"></div>
      </div>

      <!-- Exercise Search -->
      <div class="card mb-16">
        <div class="card-header"><span class="card-title">Add Exercise</span></div>
        <div class="form-group">
          <input class="form-input" [(ngModel)]="searchQuery" (input)="searchExercises()" placeholder="🔍 Search exercises...">
        </div>
        <div *ngIf="searchResults.length" style="display:flex;flex-wrap:wrap;gap:8px">
          <div *ngFor="let ex of searchResults" class="chip" (click)="addExercise(ex)" style="cursor:pointer">
            {{ex.name}} <span class="badge badge-purple" style="margin-left:4px;font-size:9px">{{ex.category}}</span>
          </div>
        </div>
        <div *ngIf="!searchResults.length && searchQuery" class="empty-state" style="padding:16px">
          <p>No exercises found. Try a different search.</p>
        </div>
      </div>

      <!-- Exercises Added -->
      <div *ngFor="let ex of exercises; let i = index" class="card mb-16 animate-slide">
        <div class="card-header">
          <div>
            <span class="card-title">{{ex.exercise.name}}</span>
            <span class="badge badge-purple" style="margin-left:8px">{{ex.exercise.category}}</span>
          </div>
          <button class="btn btn-sm btn-secondary" (click)="removeExercise(i)">✕ Remove</button>
        </div>
        <table class="table">
          <thead><tr><th>Set</th><th>Weight (kg)</th><th>Reps</th><th></th></tr></thead>
          <tbody>
            <tr *ngFor="let set of ex.sets; let j = index">
              <td style="font-weight:600;color:var(--accent-primary)">{{j+1}}</td>
              <td><input class="form-input" type="number" [(ngModel)]="set.weight" style="width:100px" placeholder="0"></td>
              <td><input class="form-input" type="number" [(ngModel)]="set.reps" style="width:80px" placeholder="0"></td>
              <td><button class="btn btn-sm btn-secondary" (click)="removeSet(i,j)">✕</button></td>
            </tr>
          </tbody>
        </table>
        <button class="btn btn-sm btn-secondary mt-16" (click)="addSet(i)">+ Add Set</button>
      </div>

      <div *ngIf="!exercises.length" class="card empty-state">
        <div class="icon">🏋️</div>
        <h3>No exercises added</h3>
        <p>Search and add exercises above to start logging your workout</p>
      </div>

      <div *ngIf="successMsg" class="toast toast-success">{{successMsg}}</div>
    </div>
  `
})
export class WorkoutComponent implements OnInit {
    workoutName = ''; workoutDate = new Date().toISOString().split('T')[0];
    searchQuery = ''; searchResults: any[] = [];
    exercises: any[] = []; saving = false; successMsg = '';

    constructor(private api: ApiService) { }
    ngOnInit() { }

    searchExercises() {
        if (this.searchQuery.length < 2) { this.searchResults = []; return; }
        this.api.searchExercises(this.searchQuery).subscribe(r => this.searchResults = r);
    }

    addExercise(ex: any) {
        this.exercises.push({ exercise: ex, sets: [{ weight: null, reps: null }] });
        this.searchResults = []; this.searchQuery = '';
    }

    removeExercise(i: number) { this.exercises.splice(i, 1); }
    addSet(i: number) { this.exercises[i].sets.push({ weight: null, reps: null }); }
    removeSet(i: number, j: number) { this.exercises[i].sets.splice(j, 1); }

    saveWorkout() {
        this.saving = true;
        const payload = {
            date: this.workoutDate, name: this.workoutName,
            exercises: this.exercises.map((e, idx) => ({
                exerciseId: e.exercise.id, orderIndex: idx,
                sets: e.sets.map((s: any, si: number) => ({ setNumber: si + 1, weight: s.weight, reps: s.reps, completed: true }))
            }))
        };
        this.api.createWorkout(payload).subscribe({
            next: () => {
                this.successMsg = '✅ Workout saved successfully!';
                this.exercises = []; this.workoutName = '';
                setTimeout(() => this.successMsg = '', 3000);
                this.saving = false;
            },
            error: () => { this.saving = false; }
        });
    }
}

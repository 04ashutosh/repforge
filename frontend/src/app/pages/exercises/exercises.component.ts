import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
    selector: 'app-exercises',
    standalone: true,
    imports: [CommonModule, FormsModule],
    template: `
    <div class="animate-fade">
      <div class="page-header flex-between">
        <div><h1 class="page-title">Exercise Library</h1><p class="page-subtitle">Browse and manage exercises by muscle group</p></div>
        <button class="btn btn-primary" (click)="showCreate=true">+ Custom Exercise</button>
      </div>

      <!-- Category Filter -->
      <div class="chip-group mb-16">
        <span class="chip" [class.active]="!selectedCategory" (click)="selectedCategory='';loadExercises()">All</span>
        <span *ngFor="let cat of categories" class="chip" [class.active]="selectedCategory===cat" (click)="selectedCategory=cat;filterByCategory()">
          {{getCategoryIcon(cat)}} {{cat}}
        </span>
      </div>

      <!-- Search -->
      <div class="form-group"><input class="form-input" [(ngModel)]="searchQ" (input)="search()" placeholder="🔍 Search exercises..."></div>

      <!-- Exercise Grid -->
      <div class="grid-3 mt-16">
        <div *ngFor="let ex of filteredExercises" class="card" style="padding:16px">
          <div class="flex-between">
            <span style="font-weight:600;font-size:14px">{{ex.name}}</span>
            <span *ngIf="ex.isCustom" class="badge badge-green" style="font-size:9px">Custom</span>
          </div>
          <div style="margin-top:8px">
            <span class="badge badge-purple">{{ex.category}}</span>
            <span class="badge badge-blue" style="margin-left:4px">{{ex.exerciseType}}</span>
          </div>
        </div>
      </div>

      <!-- Create Modal -->
      <div class="modal-overlay" *ngIf="showCreate" (click)="showCreate=false">
        <div class="modal animate-fade" (click)="$event.stopPropagation()">
          <h2 class="modal-title">Create Custom Exercise</h2>
          <div class="form-group"><label class="form-label">Name</label>
            <input class="form-input" [(ngModel)]="newEx.name" placeholder="Exercise name"></div>
          <div class="form-group"><label class="form-label">Category</label>
            <select class="form-select" [(ngModel)]="newEx.category">
              <option *ngFor="let c of categories" [value]="c">{{c}}</option>
            </select></div>
          <div class="form-group"><label class="form-label">Type</label>
            <select class="form-select" [(ngModel)]="newEx.exerciseType">
              <option value="WEIGHT_REPS">Weight & Reps</option><option value="BODYWEIGHT">Bodyweight</option>
              <option value="TIME">Time</option><option value="DISTANCE">Distance</option>
            </select></div>
          <div class="form-group"><label class="form-label">Notes</label>
            <input class="form-input" [(ngModel)]="newEx.notes" placeholder="Optional notes"></div>
          <button class="btn btn-primary" (click)="createExercise()" style="width:100%">Create Exercise</button>
        </div>
      </div>
    </div>
  `
})
export class ExercisesComponent implements OnInit {
    exercises: any[] = []; filteredExercises: any[] = [];
    categories: string[] = []; selectedCategory = ''; searchQ = '';
    showCreate = false;
    newEx: any = { name: '', category: 'CHEST', exerciseType: 'WEIGHT_REPS', notes: '' };

    constructor(private api: ApiService) { }

    ngOnInit() { this.loadExercises(); this.api.getCategories().subscribe(c => this.categories = c); }

    loadExercises() { this.api.getExercises().subscribe(e => { this.exercises = e; this.filteredExercises = e; }); }

    filterByCategory() {
        this.filteredExercises = this.selectedCategory ? this.exercises.filter(e => e.category === this.selectedCategory) : this.exercises;
    }

    search() {
        if (this.searchQ.length >= 2) {
            this.api.searchExercises(this.searchQ).subscribe(r => this.filteredExercises = r);
        } else { this.filterByCategory(); }
    }

    createExercise() {
        this.api.createExercise(this.newEx).subscribe(() => {
            this.showCreate = false; this.loadExercises();
            this.newEx = { name: '', category: 'CHEST', exerciseType: 'WEIGHT_REPS', notes: '' };
        });
    }

    getCategoryIcon(cat: string): string {
        const icons: any = { CHEST: '🫁', BACK: '🔙', SHOULDERS: '🤷', BICEPS: '💪', TRICEPS: '🦾', LEGS: '🦵', ABS: '🎯', CARDIO: '❤️' };
        return icons[cat] || '🏋️';
    }
}

import { Component, OnInit, ViewChild, ElementRef, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Chart, registerables } from 'chart.js';
Chart.register(...registerables);

@Component({
    selector: 'app-progress', standalone: true, imports: [CommonModule, FormsModule],
    template: `
    <div class="animate-fade">
      <div class="page-header"><h1 class="page-title">Progress & Analytics</h1>
        <p class="page-subtitle">Track strength gains and PRs</p></div>
      <div class="card mb-16">
        <div class="card-header"><span class="card-title">🏆 Personal Records</span></div>
        <div *ngIf="prs.length" style="display:flex;gap:12px;flex-wrap:wrap">
          <div *ngFor="let pr of prs" class="card" style="flex:1;min-width:200px;padding:16px;background:var(--bg-input)">
            <div class="pr-badge" style="margin-bottom:8px">🏆 {{pr.prType}}</div>
            <div style="font-size:20px;font-weight:800">{{pr.weight}}kg × {{pr.reps}}</div>
            <div style="font-size:11px;color:var(--text-muted)">{{pr.date}}</div>
          </div>
        </div>
        <div *ngIf="!prs.length" class="empty-state" style="padding:20px"><p>No PRs yet!</p></div>
      </div>
      <div class="card mb-16">
        <div class="card-header"><span class="card-title">📈 Strength Progress</span></div>
        <select class="form-select" [(ngModel)]="selEx" (change)="loadProgress()" style="margin-bottom:12px">
          <option [value]="0">Select exercise</option>
          <option *ngFor="let ex of exercises" [value]="ex.id">{{ex.name}}</option>
        </select>
        <canvas #sChart width="600" height="250"></canvas>
      </div>
      <div class="card mb-16">
        <div class="card-header"><span class="card-title">💪 Muscle Groups (30d)</span></div>
        <div class="grid-4" *ngIf="mg.length">
          <div *ngFor="let m of mg" class="card" style="padding:16px;text-align:center;background:var(--bg-input)">
            <div style="font-weight:700">{{m.muscleGroup}}</div>
            <div style="font-size:13px;color:var(--text-secondary)">{{m.workoutCount}} times</div>
          </div>
        </div>
      </div>
      <div class="card"><div class="card-header"><span class="card-title">📊 Weekly Nutrition</span></div>
        <canvas #nChart width="600" height="250"></canvas></div>
    </div>`
})
export class ProgressComponent implements OnInit, AfterViewInit {
    @ViewChild('sChart') sRef!: ElementRef;
    @ViewChild('nChart') nRef!: ElementRef;
    prs: any[] = []; exercises: any[] = []; mg: any[] = []; selEx = 0;
    private sc: any; private nc: any;
    constructor(private api: ApiService) { }
    ngOnInit() {
        this.api.getPRs().subscribe(p => this.prs = p);
        this.api.getExercises().subscribe(e => this.exercises = e);
        this.api.getMuscleGroups().subscribe(m => this.mg = m);
    }
    ngAfterViewInit() {
        this.api.getWeeklyNutrition().subscribe(d => { if (d?.dailyData) this.renderN(d.dailyData); });
    }
    loadProgress() {
        if (!this.selEx) return;
        this.api.getStrengthProgress(this.selEx).subscribe(d => { if (d?.dataPoints) this.renderS(d); });
    }
    renderS(d: any) {
        if (this.sc) this.sc.destroy();
        const ctx = this.sRef?.nativeElement; if (!ctx) return;
        this.sc = new Chart(ctx, {
            type: 'line', data: {
                labels: d.dataPoints.map((p: any) => new Date(p.date).toLocaleDateString('en', { month: 'short', day: 'numeric' })),
                datasets: [{ label: 'Est.1RM', data: d.dataPoints.map((p: any) => p.estimated1RM), borderColor: '#6c5ce7', backgroundColor: 'rgba(108,92,231,0.1)', fill: true, tension: .4 },
                { label: 'Max Weight', data: d.dataPoints.map((p: any) => p.maxWeight), borderColor: '#00b894', tension: .4 }]
            }, options: { responsive: true, plugins: { legend: { labels: { color: '#9494b0' } } }, scales: { x: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } }, y: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } } } }
        });
    }
    renderN(data: any[]) {
        const ctx = this.nRef?.nativeElement; if (!ctx) return;
        this.nc = new Chart(ctx, {
            type: 'line', data: {
                labels: data.map(d => new Date(d.date).toLocaleDateString('en', { weekday: 'short' })),
                datasets: [{ label: 'Calories', data: data.map(d => d.calories), borderColor: '#6c5ce7', tension: .4 },
                { label: 'Protein(g×10)', data: data.map(d => d.protein * 10), borderColor: '#00b894', tension: .4 }]
            }, options: { responsive: true, plugins: { legend: { labels: { color: '#9494b0' } } }, scales: { x: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } }, y: { ticks: { color: '#6a6a85' }, grid: { color: 'rgba(42,42,64,0.3)' } } } }
        });
    }
}

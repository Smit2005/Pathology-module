import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PathologyService, TestOrder, TestResult } from '../../services/pathology.service';

@Component({
  selector: 'app-result-entry',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container">
      <div class="card">
        <h2>Result Entry</h2>

        <div class="form-row" style="margin-bottom:16px;">
          <div class="field">
            <label>Select Order</label>
            <select [(ngModel)]="selectedOrderId" (change)="onOrderSelect()">
              <option [value]="0">-- Select Order --</option>
              <option *ngFor="let o of orders" [value]="o.id">
                {{ o.orderNumber }} -- {{ o.patientName }} ({{ o.testName }})
              </option>
            </select>
          </div>
        </div>

        <ng-container *ngIf="selectedOrderId">
          <form (ngSubmit)="submitResult()" #f="ngForm">
            <div class="form-row">
              <div class="field">
                <label>Result Value *</label>
                <input name="resultValue" [(ngModel)]="form.resultValue" required placeholder="e.g. 9.2 x10^9/L" />
              </div>
            </div>
            <div class="form-row">
              <div class="field">
                <label>Technician Notes</label>
                <textarea name="technicianNotes" [(ngModel)]="form.technicianNotes" placeholder="Optional remarks..."></textarea>
              </div>
            </div>
            <button type="submit" class="btn btn-primary" [disabled]="f.invalid">Save Result</button>
            <div *ngIf="successMsg" class="msg-success">{{ successMsg }}</div>
            <div *ngIf="errorMsg" class="msg-error">{{ errorMsg }}</div>
          </form>

          <div class="section-title">Pending Results</div>
          <table>
            <thead>
              <tr><th>#</th><th>Result Value</th><th>Notes</th><th>Status</th><th>Action</th></tr>
            </thead>
            <tbody>
              <tr *ngFor="let r of pendingResults; let i = index">
                <td>{{ i + 1 }}</td>
                <td>{{ r.resultValue }}</td>
                <td>{{ r.technicianNotes }}</td>
                <td><span class="badge badge-pending">{{ r.status }}</span></td>
                <td><button class="btn btn-success" (click)="markDone(r.id!)">Mark Completed</button></td>
              </tr>
              <tr *ngIf="pendingResults.length === 0">
                <td colspan="5" style="text-align:center;color:#999;">No pending results</td>
              </tr>
            </tbody>
          </table>

          <div class="section-title">Completed Results</div>
          <table>
            <thead>
              <tr><th>#</th><th>Result Value</th><th>Notes</th><th>Completed At</th></tr>
            </thead>
            <tbody>
              <tr *ngFor="let r of completedResults; let i = index">
                <td>{{ i + 1 }}</td>
                <td>{{ r.resultValue }}</td>
                <td>{{ r.technicianNotes }}</td>
                <td>{{ r.completedTime | date:'dd/MM/yyyy HH:mm' }}</td>
              </tr>
              <tr *ngIf="completedResults.length === 0">
                <td colspan="4" style="text-align:center;color:#999;">No completed results</td>
              </tr>
            </tbody>
          </table>
        </ng-container>
      </div>
    </div>
  `
})
export class ResultEntryComponent implements OnInit {
  form: Partial<TestResult> = { resultValue: '', technicianNotes: '' };
  orders: TestOrder[] = [];
  selectedOrderId: number = 0;
  pendingResults: TestResult[] = [];
  completedResults: TestResult[] = [];
  successMsg = '';
  errorMsg = '';

  constructor(private pathologyService: PathologyService) {}

  ngOnInit() {
    this.pathologyService.getAllTestOrders().subscribe(data => this.orders = data);
  }

  onOrderSelect() {
    if (!this.selectedOrderId) return;
    this.loadResults();
  }

  loadResults() {
    this.pathologyService.getResultsByOrderId(this.selectedOrderId).subscribe(data => this.pendingResults = data);
    this.pathologyService.getCompletedResultsByOrderId(this.selectedOrderId).subscribe(data => this.completedResults = data);
  }

  submitResult() {
    this.successMsg = '';
    this.errorMsg = '';
    const payload: TestResult = {
      testOrderId: this.selectedOrderId,
      resultValue: this.form.resultValue || '',
      technicianNotes: this.form.technicianNotes || ''
    };
    this.pathologyService.createTestResult(payload).subscribe({
      next: () => {
        this.successMsg = 'Result saved!';
        this.form = { resultValue: '', technicianNotes: '' };
        this.loadResults();
      },
      error: (err: { error?: { error?: string } }) => this.errorMsg = err?.error?.error || 'Failed to save result'
    });
  }

  markDone(id: number) {
    this.pathologyService.markCompleted(id).subscribe({
      next: () => this.loadResults(),
      error: () => this.errorMsg = 'Failed to mark as completed'
    });
  }
}

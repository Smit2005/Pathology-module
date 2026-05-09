import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PathologyService, TestMaster } from '../../services/pathology.service';

@Component({
  selector: 'app-test-master',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container">
      <div class="card">
        <h2>Test Master</h2>

        <form (ngSubmit)="submit()" #f="ngForm">
          <div class="form-row">
            <div class="field">
              <label>Test Name *</label>
              <input name="name" [(ngModel)]="form.name" required placeholder="e.g. Complete Blood Count" />
            </div>
            <div class="field">
              <label>Code *</label>
              <input name="code" [(ngModel)]="form.code" required placeholder="e.g. CBC" />
            </div>
            <div class="field">
              <label>Sample Type</label>
              <input name="sampleType" [(ngModel)]="form.sampleType" placeholder="e.g. Blood" />
            </div>
          </div>
          <div class="form-row">
            <div class="field">
              <label>Normal Range</label>
              <input name="normalRange" [(ngModel)]="form.normalRange" placeholder="e.g. 4.5 - 11.0 x10^9/L" />
            </div>
            <div class="field">
              <label>Price (Rs.) *</label>
              <input name="price" type="number" [(ngModel)]="form.price" required placeholder="e.g. 500" />
            </div>
            <div class="field" style="justify-content: flex-end;">
              <button type="submit" class="btn btn-primary" [disabled]="f.invalid">Add Test</button>
            </div>
          </div>
          <div *ngIf="successMsg" class="msg-success">{{ successMsg }}</div>
          <div *ngIf="errorMsg" class="msg-error">{{ errorMsg }}</div>
        </form>
      </div>

      <div class="card">
        <div class="search-row">
          <input [(ngModel)]="searchTerm" (input)="onSearch()" placeholder="Search by test name..." />
        </div>
        <table>
          <thead>
            <tr>
              <th>#</th><th>Name</th><th>Code</th><th>Sample Type</th><th>Normal Range</th><th>Price</th><th>Action</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let t of tests; let i = index">
              <td>{{ i + 1 }}</td>
              <td>{{ t.name }}</td>
              <td><code>{{ t.code }}</code></td>
              <td>{{ t.sampleType }}</td>
              <td>{{ t.normalRange }}</td>
              <td>Rs.{{ t.price }}</td>
              <td><button class="btn btn-danger" (click)="deleteTest(t.id!)">Delete</button></td>
            </tr>
            <tr *ngIf="tests.length === 0">
              <td colspan="7" style="text-align:center;color:#999;">No tests found</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `
})
export class TestMasterComponent implements OnInit {
  form: TestMaster = { name: '', code: '', sampleType: '', normalRange: '', price: 0 };
  tests: TestMaster[] = [];
  searchTerm = '';
  successMsg = '';
  errorMsg = '';

  constructor(private pathologyService: PathologyService) {}

  ngOnInit() {
    this.loadTests();
  }

  loadTests() {
    this.pathologyService.getAllTestMasters(this.searchTerm || undefined).subscribe({
      next: data => this.tests = data,
      error: () => this.errorMsg = 'Failed to load tests'
    });
  }

  onSearch() {
    this.loadTests();
  }

  submit() {
    this.successMsg = '';
    this.errorMsg = '';
    this.pathologyService.createTestMaster(this.form).subscribe({
      next: () => {
        this.successMsg = 'Test added successfully!';
        this.form = { name: '', code: '', sampleType: '', normalRange: '', price: 0 };
        this.loadTests();
      },
      error: (err: { error?: { error?: string } }) => this.errorMsg = err?.error?.error || 'Failed to create test'
    });
  }

  deleteTest(id: number) {
    if (!confirm('Delete this test?')) return;
    this.pathologyService.deleteTestMaster(id).subscribe({
      next: () => this.loadTests(),
      error: () => this.errorMsg = 'Failed to delete test'
    });
  }
}

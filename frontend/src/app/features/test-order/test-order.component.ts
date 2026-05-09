import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PathologyService, TestMaster, TestOrder } from '../../services/pathology.service';

@Component({
  selector: 'app-test-order',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container">
      <div class="card">
        <h2>Create Test Order</h2>
        <form (ngSubmit)="submit()" #f="ngForm">
          <div class="form-row">
            <div class="field">
              <label>Patient Name *</label>
              <input name="patientName" [(ngModel)]="form.patientName" required placeholder="Full name" />
            </div>
            <div class="field">
              <label>Phone</label>
              <input name="phone" [(ngModel)]="form.phone" placeholder="Mobile number" />
            </div>
            <div class="field">
              <label>Select Test *</label>
              <select name="testMasterId" [(ngModel)]="form.testMasterId" required>
                <option value="">-- Select Test --</option>
                <option *ngFor="let t of tests" [value]="t.id">{{ t.name }} ({{ t.code }})</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="field">
              <button type="submit" class="btn btn-primary" [disabled]="f.invalid">Create Order</button>
            </div>
          </div>
          <div *ngIf="successMsg" class="msg-success">{{ successMsg }}</div>
          <div *ngIf="errorMsg" class="msg-error">{{ errorMsg }}</div>
        </form>
      </div>

      <div class="card">
        <div class="tabs">
          <div class="tab" [class.active]="activeTab === 'all'" (click)="switchTab('all')">All Orders</div>
          <div class="tab" [class.active]="activeTab === 'today'" (click)="switchTab('today')">Today's Orders</div>
        </div>
        <table>
          <thead>
            <tr><th>#</th><th>Order No.</th><th>Patient</th><th>Phone</th><th>Test</th><th>Status</th><th>Date</th></tr>
          </thead>
          <tbody>
            <tr *ngFor="let o of orders; let i = index">
              <td>{{ i + 1 }}</td>
              <td><strong>{{ o.orderNumber }}</strong></td>
              <td>{{ o.patientName }}</td>
              <td>{{ o.phone }}</td>
              <td>{{ o.testName }}</td>
              <td><span class="badge" [class.badge-pending]="o.status === 'PENDING'" [class.badge-completed]="o.status === 'COMPLETED'">{{ o.status }}</span></td>
              <td>{{ o.orderDate | date:'dd/MM/yyyy HH:mm' }}</td>
            </tr>
            <tr *ngIf="orders.length === 0">
              <td colspan="7" style="text-align:center;color:#999;">No orders found</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `
})
export class TestOrderComponent implements OnInit {
  form: TestOrder = { patientName: '', phone: '', testMasterId: 0 };
  tests: TestMaster[] = [];
  orders: TestOrder[] = [];
  activeTab = 'all';
  successMsg = '';
  errorMsg = '';

  constructor(private pathologyService: PathologyService) {}

  ngOnInit() {
    this.pathologyService.getAllTestMasters().subscribe(data => this.tests = data);
    this.loadOrders();
  }

  switchTab(tab: string) {
    this.activeTab = tab;
    this.loadOrders();
  }

  loadOrders() {
    const obs = this.activeTab === 'today'
      ? this.pathologyService.getTodayOrders()
      : this.pathologyService.getAllTestOrders();
    obs.subscribe({ next: data => this.orders = data, error: () => this.errorMsg = 'Failed to load orders' });
  }

  submit() {
    this.successMsg = '';
    this.errorMsg = '';
    this.form.orderDate = Date.now();
    this.pathologyService.createTestOrder(this.form).subscribe({
      next: () => {
        this.successMsg = 'Order created successfully!';
        this.form = { patientName: '', phone: '', testMasterId: 0 };
        this.loadOrders();
      },
      error: (err: { error?: { error?: string } }) => this.errorMsg = err?.error?.error || 'Failed to create order'
    });
  }
}

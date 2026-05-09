import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface TestMaster {
  id?: number;
  name: string;
  code: string;
  sampleType: string;
  normalRange: string;
  price: number;
  active?: boolean;
  createdTime?: number;
  updatedTime?: number;
}

export interface TestOrder {
  id?: number;
  orderNumber?: string;
  patientName: string;
  phone: string;
  testMasterId: number;
  orderDate?: number;
  status?: string;
  testName?: string;
  createdTime?: number;
  updatedTime?: number;
}

export interface TestResult {
  id?: number;
  testOrderId: number;
  resultValue: string;
  technicianNotes: string;
  status?: string;
  completedTime?: number;
  createdTime?: number;
  updatedTime?: number;
}

@Injectable({ providedIn: 'root' })
export class PathologyService {

  private base = '/api';

  constructor(private http: HttpClient) {}

  // Test Master
  createTestMaster(data: TestMaster): Observable<TestMaster> {
    return this.http.post<TestMaster>(`${this.base}/test-master`, data);
  }

  getAllTestMasters(search?: string): Observable<TestMaster[]> {
    let params = new HttpParams();
    if (search) params = params.set('search', search);
    return this.http.get<TestMaster[]>(`${this.base}/test-master`, { params });
  }

  deleteTestMaster(id: number): Observable<boolean> {
    return this.http.delete<boolean>(`${this.base}/test-master/${id}`);
  }

  // Test Order
  createTestOrder(data: TestOrder): Observable<TestOrder> {
    return this.http.post<TestOrder>(`${this.base}/test-order`, data);
  }

  getAllTestOrders(): Observable<TestOrder[]> {
    return this.http.get<TestOrder[]>(`${this.base}/test-order`);
  }

  getTodayOrders(): Observable<TestOrder[]> {
    return this.http.get<TestOrder[]>(`${this.base}/test-order/today`);
  }

  // Test Result
  createTestResult(data: TestResult): Observable<TestResult> {
    return this.http.post<TestResult>(`${this.base}/test-result`, data);
  }

  markCompleted(id: number): Observable<TestResult> {
    return this.http.patch<TestResult>(`${this.base}/test-result/${id}/complete`, {});
  }

  getResultsByOrderId(orderId: number): Observable<TestResult[]> {
    return this.http.get<TestResult[]>(`${this.base}/test-result/order/${orderId}`);
  }

  getCompletedResultsByOrderId(orderId: number): Observable<TestResult[]> {
    return this.http.get<TestResult[]>(`${this.base}/test-result/order/${orderId}/completed`);
  }
}

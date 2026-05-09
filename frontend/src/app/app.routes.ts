import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'test-master', pathMatch: 'full' },
  { path: 'test-master', loadComponent: () => import('./features/test-master/test-master.component').then(m => m.TestMasterComponent) },
  { path: 'test-order', loadComponent: () => import('./features/test-order/test-order.component').then(m => m.TestOrderComponent) },
  { path: 'result-entry', loadComponent: () => import('./features/result-entry/result-entry.component').then(m => m.ResultEntryComponent) }
];

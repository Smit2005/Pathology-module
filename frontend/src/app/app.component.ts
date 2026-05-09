import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <nav>
      <span class="title">Pathology Module</span>
      <a routerLink="/test-master" routerLinkActive="active">Test Master</a>
      <a routerLink="/test-order" routerLinkActive="active">Test Orders</a>
      <a routerLink="/result-entry" routerLinkActive="active">Result Entry</a>
    </nav>
    <router-outlet></router-outlet>
  `
})
export class AppComponent {}

import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';
 
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
 
@Component({
  selector: 'app-landing',
  standalone: true,
  imports: [CommonModule,MatToolbarModule,MatCardModule,MatButtonModule],
  templateUrl: './landing.component.html',
  styleUrl: './landing.component.css'
})
export class LandingComponent {
 
  images = [
  '/assets/logo.jpg',
  '/assets/landing2.jpg',
  '/assets/landing3.jpg',
  '/assets/landing4.jpg'
];
   constructor(private router: Router) {}
 
  goToLogin(): void {
    this.router.navigate(['/login']);
  }
  currentIndex = 0;

ngOnInit() {
  setInterval(() => {
    this.currentIndex =
      (this.currentIndex + 1) % this.images.length;
  }, 3000);
}
}
 
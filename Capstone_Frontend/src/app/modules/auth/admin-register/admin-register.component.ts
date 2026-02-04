import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-admin-register',
  standalone: true,
  imports: [CommonModule, FormsModule,RouterLink],
  templateUrl: './admin-register.component.html',
  styleUrl: './admin-register.component.css'
})
export class AdminRegisterComponent {

  username = '';
  password = '';
  secretKey = '';
  message = '';
  error = '';

  constructor(
    private http: HttpClient,
    private router: Router
  ) {}

  registerAdmin(): void {
    this.error = '';
    this.message = '';

    const payload = {
      username: this.username,
      password: this.password,
      secretKey: this.secretKey
    };

    this.http.post(
      `${environment.apiBaseUrl}/auth/register-admin`,
      payload
    ).subscribe({
      next: () => {
        this.message = 'Admin registered successfully';
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 1500);
      },
      error: err => {
        this.error = err.error?.message || 'Invalid admin secret key';
      }
    });
  }
}

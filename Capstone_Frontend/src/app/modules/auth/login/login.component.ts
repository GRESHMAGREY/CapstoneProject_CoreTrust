import { Component } from '@angular/core';
import { Router, RouterLink, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
 
@Component({
  selector: 'app-login',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterModule,
    RouterLink
    ],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
 
  isAdminLogin = false;
  username = '';
  password = '';
  errorMessage = '';
 
  constructor(
    private authService: AuthService,
    private router: Router
  ) {}
 
login(): void {
  this.errorMessage = '';
 
  this.authService.login(this.username, this.password).subscribe({
    next: (res: any) => {
 
      localStorage.setItem('token', res.token);
      localStorage.setItem('role', res.role);
      localStorage.setItem('userId', res.userId.toString());
      localStorage.setItem('username', res.username);
 
 
      if (res.role === 'ADMIN') {
        this.router.navigate(['/admin/profile']);
      } else {
        this.router.navigate(['/user/dashboard']);
      }
    },
    error: () => {
      this.errorMessage = 'Invalid username or password';
    }
  });
}
 
 
   goToRegister(): void {
    this.router.navigate(['/register']);
  }
}
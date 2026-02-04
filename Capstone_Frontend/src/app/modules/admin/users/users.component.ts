import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';
 
@Component({
  selector: 'app-admin-users',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './users.component.html',
  styleUrl: './users.component.css'
})
export class UsersComponent implements OnInit {
 
  users: any[] = [];
  loading = true;
 
  constructor(private http: HttpClient) {}
 
  ngOnInit(): void {
    this.loadUsers();
  }
 
  loadUsers(): void {
    this.http.get<any[]>(`${environment.apiBaseUrl}/admin/users`)
      .subscribe({
        next: data => {
          this.users = data;
          this.loading = false;
        },
        error: err => {
          console.error('Error loading users', err);
          this.loading = false;
        }
      });
  }
 
  deactivateUser(userId: number): void {
    if (!confirm('Are you sure you want to deactivate this user?')) {
      return;
    }
 
    this.http.delete(
      `${environment.apiBaseUrl}/admin/users/${userId}`
    ).subscribe({
      next: () => {
        alert('User deactivated');
        this.loadUsers();
      },
      error: () => alert('User Deactivated')
    });
  }
}
 
 

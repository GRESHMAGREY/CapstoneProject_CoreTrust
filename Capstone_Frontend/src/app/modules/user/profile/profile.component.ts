import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';
import { RouterModule } from '@angular/router';
 
@Component({
  selector: 'app-user-profile',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent,RouterModule],
  templateUrl: './profile.component.html',
  styleUrl: './profile.component.css'
})
export class ProfileComponent implements OnInit {
  userId = Number(localStorage.getItem('userId'));
  userBasic: any = null;
  noAccount = false;
  account: any;
  loading = true;
  editMode = false;
  message = '';

  constructor(private http: HttpClient) {}
 
  ngOnInit(): void {
    this.loadBasicUser();
    this.loadProfile();
  }
 
  loadBasicUser() {
    this.http.get(`${environment.apiBaseUrl}/users/${this.userId}`)
      .subscribe({
        next: data => this.userBasic = data
      });
  }

  loadProfile() {
    this.http.get(
      `${environment.apiBaseUrl}/accounts/viewAccountByCustomer/${this.userId}`
    ).subscribe({
      next: data => {
        this.account = data;
        this.noAccount = false;
        this.loading = false;
      },
      error: () => {
        this.noAccount = true;
        this.loading = false;
      }
    });
  }
 
  enableEdit() {
    if (this.account.status !== 'APPROVED') {
      this.message = 'Profile can be edited only after account approval';
      return;
    }
    this.editMode = true;
    this.message = '';
  }
 
  updateProfile() {
 
    if (!this.account.email.match(/^[^\s@]+@[^\s@]+\.[^\s@]+$/)) {
      this.message = 'Invalid email format';
      return;
    }
 
    if (!this.account.mobile.match(/^[0-9]{10}$/)) {
      this.message = 'Mobile number must be 10 digits';
      return;
    }
 
    this.http.put(
      `${environment.apiBaseUrl}/accounts/${this.account.accountId}`,
      this.account
    ).subscribe({
      next: () => {
        this.message = 'Profile updated successfully';
        this.editMode = false;
      },
      error: () => {
        this.message = 'Failed to update profile';
      }
    });
  }
}
 
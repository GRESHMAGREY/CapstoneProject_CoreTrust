import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-admin-profile',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './profile.component.html',
  styleUrl: './profile.component.css'
})
export class ProfileComponent implements OnInit {

  profile: any = {
    fullName: '',
    email: '',
    phoneNumber: '',
    address: ''
  };

  loading = true;
  profileExists = false;
  editMode = false;   

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadProfile();
  }

  loadProfile(): void {
    this.http.get<any>(`${environment.apiBaseUrl}/users/admin/profile`)
      .subscribe({
        next: data => {
          this.profile = data;
          this.profileExists = true;
          this.editMode = false;  
          this.loading = false;
        },
        error: () => {
          this.profileExists = false;
          this.editMode = true;   
          this.loading = false;
        }
      });
  }

  saveProfile(): void {
    const apiCall = this.profileExists
      ? this.http.put(`${environment.apiBaseUrl}/users/admin/profile`, this.profile)
      : this.http.post(`${environment.apiBaseUrl}/users/admin/profile`, this.profile);

    apiCall.subscribe({
      next: () => {
        alert('Profile saved successfully');
        this.profileExists = true;
        this.editMode = false;   
      },
      error: () => alert('Failed to save profile')
    });
  }

  enableEdit(): void {
    this.editMode = true;
  }
}

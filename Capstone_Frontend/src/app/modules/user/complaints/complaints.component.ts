import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-user-complaints',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './complaints.component.html',
  styleUrl: './complaints.component.css'
})
export class ComplaintsComponent implements OnInit {

  userId = Number(localStorage.getItem('userId'));

  complaints: any[] = [];
  loading = true;

  subject = '';
  description = '';
  message = '';
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadComplaints();
  }

  loadComplaints(): void {
    this.http.get<any[]>(
      `${environment.apiBaseUrl}/complaints/user/${this.userId}`
    ).subscribe({
      next: data => {
        this.complaints = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.error = 'Failed to load complaints';
      }
    });
  }
  submitComplaint(): void {

    this.message = '';
    this.error = '';

    if (!this.subject || !this.description) {
      this.error = 'Subject and description are required';
      return;
    }

    const payload = {
      userId: this.userId,
      subject: this.subject,
      description: this.description
    };

    this.http.post(
      `${environment.apiBaseUrl}/complaints`,
      payload
    ).subscribe({
      next: () => {
        this.message = 'Complaint submitted successfully';
        this.subject = '';
        this.description = '';
        this.loadComplaints(); 
      },
      error: () => {
        this.error = 'Failed to submit complaint';
      }
    });
  }
}


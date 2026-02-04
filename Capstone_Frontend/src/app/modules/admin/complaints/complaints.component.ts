import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-admin-complaints',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './complaints.component.html',
  styleUrl: './complaints.component.css'
})
export class ComplaintsComponent implements OnInit {

  complaints: any[] = [];
  loading = true;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadComplaints();
  }

  loadComplaints(): void {
    this.http.get<any[]>(`${environment.apiBaseUrl}/complaints/admin/all`)
      .subscribe({
        next: data => {
          this.complaints = data;
          this.loading = false;
        },
        error: err => {
          console.error('Error loading complaints', err);
          this.loading = false;
        }
      });
  }

  updateStatus(complaintId: number, status: string): void {
    this.http.put(
      `${environment.apiBaseUrl}/complaints/admin/${complaintId}?status=${status}`,
      {}
    ).subscribe({
      next: () => {
        alert('Complaint status updated');
        this.loadComplaints();
      },
      error: () => alert('Failed to update status')
    });
  }
}

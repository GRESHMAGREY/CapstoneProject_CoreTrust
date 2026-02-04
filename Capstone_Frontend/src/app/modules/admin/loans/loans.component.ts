import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-admin-loans',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './loans.component.html',
  styleUrl: './loans.component.css'
})
export class LoansComponent implements OnInit {

  loans: any[] = [];
  loading = true;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadLoans();
  }

  loadLoans(): void {
    this.http.get<any[]>(`${environment.apiBaseUrl}/admin/loan/all`)
      .subscribe({
        next: data => {
          this.loans = data;
          this.loading = false;
        },
        error: err => {
          console.error('Error loading loans', err);
          this.loading = false;
        }
      });
  }

  updateStatus(loanId: number, status: string): void {
    this.http.put(
      `${environment.apiBaseUrl}/admin/loan/updateStatus/${loanId}?status=${status}`,
      {}
    ).subscribe({
      next: () => {
        alert(`Loan ${status}`);
        this.loadLoans();
      },
      error: () => alert('Status update failed')
    });
  }
}


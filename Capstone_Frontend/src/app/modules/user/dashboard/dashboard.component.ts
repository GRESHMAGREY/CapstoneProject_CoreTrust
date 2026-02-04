import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {

  userId = Number(localStorage.getItem('userId'));
  userName: string = '';

  account: any = null;
  loans: any[] = [];
  cards: any[] = [];
  complaints: any[] = [];
  investments: string[] = [];

  isAccountApproved = false;
  showToast = false;
  toastMessage = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.userName =
      localStorage.getItem('fullName')
      || localStorage.getItem('username')
      || 'User';

    this.loadAccount();
    this.loadComplaints();
    this.loadInvestments();
  }

  loadAccount() {
    this.http.get<any>(
      `${environment.apiBaseUrl}/accounts/viewAccountByCustomer/${this.userId}`
    ).subscribe({
      next: data => {

        if (this.account?.status === 'PENDING' && data.status === 'APPROVED') {
          this.triggerToast('🎉 Your account has been approved!');
        }

        this.account = data;
        this.isAccountApproved = data?.status === 'APPROVED';

        if (this.isAccountApproved) {
          this.loadLoans();
          this.loadCards();
        }
      },
      error: () => {
        this.account = null;
        this.isAccountApproved = false;
      }
    });
  }

  loadLoans() {
    this.http.get<any[]>(
      `${environment.apiBaseUrl}/loan/viewLoansByUser/${this.userId}`
    ).subscribe(data => this.loans = data);
  }

  loadCards() {
    this.http.get<any[]>(
      `${environment.apiBaseUrl}/creditcard/viewCardsByUser/${this.userId}`
    ).subscribe(data => this.cards = data);
  }

  loadComplaints() {
    this.http.get<any[]>(
      `${environment.apiBaseUrl}/complaints/user/${this.userId}`
    ).subscribe(data => this.complaints = data);
  }

  loadInvestments() {
    this.http.get<string[]>(
      `${environment.apiBaseUrl}/investment/viewInvestmentSuggestions/${this.userId}`
    ).subscribe(data => this.investments = data);
  }

  triggerToast(message: string) {
    this.toastMessage = message;
    this.showToast = true;
    setTimeout(() => this.showToast = false, 3000);
  }
}



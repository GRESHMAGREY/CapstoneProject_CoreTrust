import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';

@Component({
  selector: 'app-user-loans',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './loans.component.html',
  styleUrl: './loans.component.css'
})
export class LoansComponent implements OnInit {
  userId = Number(localStorage.getItem('userId'));
  loans: any[] = [];
  loading = true;
  accountId: number | null = null;
  fullName = '';
  loanType = '';
  monthlyIncome: number | null = null;
  loanAmount: number | null = null;
  occupationType = '';
  incomeProofType = '';
  selfDeclaration = false;
  message = '';
  emiOptions: { tenure: number; emi: number; maxLoan: number }[] = [];
  selectedEmi: { tenure: number; emi: number; maxLoan: number } | null = null;
  maxLoanLimit = 0;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.fetchAccount();
  }

  fetchAccount(): void {
    this.http.get<any>(
      `${environment.apiBaseUrl}/accounts/viewAccountByCustomer/${this.userId}`
    ).subscribe({
      next: acc => {
        this.accountId = acc.accountId;
        this.fullName = acc.fullName;
        this.loadLoans();
      }
    });
  }

  loadLoans(): void {
    if (!this.accountId) return;

    this.loading = true;

    this.http.get<any[]>(
      `${environment.apiBaseUrl}/loan/viewLoansByUser/${this.accountId}`
    ).subscribe({
      next: data => {
        this.loans = data;
        this.loading = false;
      },
      error: () => this.loading = false
    });
  }

  getInterestRate(): number {
    switch (this.loanType) {
      case 'HOME': return 8;
      case 'GOLD': return 10;
      case 'CAR': return 9;
      case 'BUSINESS': return 15;
      default: return 14;
    }
  }

  generateEmi(): void {
    this.emiOptions = [];
    this.selectedEmi = null;

    if (!this.monthlyIncome || !this.loanType) return;

    const rate = this.getInterestRate() / 12 / 100;
    const maxEmi = this.monthlyIncome * 0.4;
    const tenures = [12, 24, 36, 48, 60];

    tenures.forEach(t => {
      const maxLoan =
        (maxEmi * (Math.pow(1 + rate, t) - 1)) /
        (rate * Math.pow(1 + rate, t));

      const emi =
        (this.loanAmount || maxLoan) * rate *
        Math.pow(1 + rate, t) /
        (Math.pow(1 + rate, t) - 1);

      this.emiOptions.push({
        tenure: t,
        emi: Math.round(emi),
        maxLoan: Math.round(maxLoan)
      });
    });

    this.maxLoanLimit = Math.max(...this.emiOptions.map(e => e.maxLoan));
  }

  applyLoan(): void {
    const alreadyApplied = this.loans.some(
      loan => loan.loanType === this.loanType
    );

    if (alreadyApplied) {
      this.message = `You have already applied for ${this.loanType} loan. You cannot apply again.`;
      return;
    }

    if (
      !this.accountId ||
      !this.loanType ||
      !this.monthlyIncome ||
      !this.loanAmount ||
      !this.selectedEmi ||
      !this.selfDeclaration
    ) {
      this.message = 'Fill all fields correctly';
      return;
    }

    if (this.loanAmount > this.selectedEmi.maxLoan) {
      this.message = `Maximum eligible amount is ₹${this.selectedEmi.maxLoan}`;
      return;
    }

    const payload = {
      accountId: this.accountId,
      fullName: this.fullName,
      loanType: this.loanType,
      monthlyIncome: this.monthlyIncome,
      loanAmount: this.loanAmount,
      tenure: this.selectedEmi.tenure,
      emi: this.selectedEmi.emi,
      occupationType: this.occupationType,
      incomeProofType: this.incomeProofType,
      selfDeclarationAccepted: this.selfDeclaration
    };

    this.http.post(
      `${environment.apiBaseUrl}/loan/applyLoan`,
      payload
    ).subscribe({
      next: () => {
        this.message = 'Loan applied successfully';
        this.loadLoans();
      },
      error: err => {
        this.message = err.error?.message || 'Loan application failed';
      }
    });
  }
}

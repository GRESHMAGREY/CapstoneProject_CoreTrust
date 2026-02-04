import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';
 
@Component({
  selector: 'app-user-credit-cards',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './credit-cards.component.html',
  styleUrl: './credit-cards.component.css'
})
export class CreditCardsComponent implements OnInit {
 
  userId = Number(localStorage.getItem('userId'));
 
  cards: any[] = [];
  loading = true;
  cardType = '';
  creditLimit: number | null = null;
  monthlyIncome: number | null = null;
  occupationType = '';
  accountId: number | null = null;
  isAccountApproved = false;
  message = '';
  creditScore: number | null = null;
  issuedCardType: string | null = null;
  constructor(private http: HttpClient) {}
 
  ngOnInit(): void {
    this.loadAccount();
    this.loadCards();
  }
  loadAccount(): void {
    this.http.get<any>(
      `${environment.apiBaseUrl}/accounts/viewAccountByCustomer/${this.userId}`
    ).subscribe({
      next: (account) => {
        if (account && account.status === 'APPROVED') {
          this.accountId = account.accountId;
          this.isAccountApproved = true;
        } else {
          this.accountId = null;
          this.isAccountApproved = false;
        }
      },
      error: () => {
        this.accountId = null;
        this.isAccountApproved = false;
      }
    });
  }
  loadCards(): void {
    this.http.get<any[]>(
      `${environment.apiBaseUrl}/creditcard/viewCardsByUser/${this.userId}`
    ).subscribe({
      next: (data) => {
        this.cards = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }
 
  getMaxLimitByCardType(type: string): number {
    switch ((type || '').toUpperCase()) {
      case 'SILVER': return 50000;
      case 'GOLD': return 100000;
      case 'PLATINUM': return 200000;
      case 'DIAMOND': return 500000;
      case 'RUBY': return 1000000;
      default: return 0;
    }
  }
   onCardTypeChange(): void {
    this.creditLimit = this.getMaxLimitByCardType(this.cardType);
    this.message = '';
  }
 
  applyCard(): void {
    this.message = '';
    this.creditScore = null;
    this.issuedCardType = null;
 
    if (!this.isAccountApproved || !this.accountId) {
      this.message = 'Account must be approved before applying for credit card';
      return;
    }
 
    if (!this.monthlyIncome || this.monthlyIncome <= 0) {
      this.message = 'Please enter monthly income';
      return;
    }
 
    if (!this.occupationType) {
      this.message = 'Please select occupation type';
      return;
    }
 
    if (!this.cardType) {
      this.message = 'Please select card type';
      return;
    }
    this.creditLimit = this.getMaxLimitByCardType(this.cardType);
 
    const requestedType = this.cardType; 
 
    const payload = {
      cardType: requestedType,
      creditLimit: this.creditLimit,
      accountId: this.accountId,
      customerId: this.userId,
      monthlyIncome: this.monthlyIncome,
      occupationType: this.occupationType
    };
 
    this.http.post<any>(
      `${environment.apiBaseUrl}/creditcard/applyCreditCard`,
      payload
    ).subscribe({
      next: (res) => {

        this.creditScore = res.creditScore;
        this.issuedCardType = res.cardType;
        this.creditLimit = res.creditLimit;
        this.cardType = res.cardType;
         if ((requestedType || '').toUpperCase() !== (res.cardType || '').toUpperCase()) {
          this.message = `You selected ${requestedType} but eligible card is ${res.cardType}, so we issued ${res.cardType}.`;
        } else {
          this.message = 'Credit card applied successfully. Waiting for admin approval.';
        }
         this.loadCards();
      },
      error: (err) => {
        this.message = err.error?.message || 'Failed to apply credit card';
      }
    });
  }
 
  getCardClass(type: string): string {
    return (type || '').toLowerCase();
  }
}
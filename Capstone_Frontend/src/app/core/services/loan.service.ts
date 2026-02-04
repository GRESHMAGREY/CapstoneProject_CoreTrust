import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environments';
import { Observable } from 'rxjs';
import { Loan } from '../../shared/models/loan.model';

@Injectable({ providedIn: 'root' })
export class LoanService {

  private baseUrl = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  getLoansByUser(customerId: number): Observable<Loan[]> {
    return this.http.get<Loan[]>(
      `${this.baseUrl}/loan/viewLoansByUser/${customerId}`
    );
  }

  applyLoan(loan: Loan): Observable<Loan> {
    return this.http.post<Loan>(
      `${this.baseUrl}/loan/applyLoan`,
      loan
    );
  }
}

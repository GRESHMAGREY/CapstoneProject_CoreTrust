import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environments';
import { Account } from '../../shared/models/account.model';

@Injectable({
  providedIn: 'root'
})
export class AccountService {

  private baseUrl = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  openAccount(account: Account): Observable<Account> {
    return this.http.post<Account>(
      `${this.baseUrl}/accounts/open`,
      account
    );
  }

  getAccountById(accountId: number): Observable<Account> {
    return this.http.get<Account>(
      `${this.baseUrl}/accounts/${accountId}`
    );
  }

 getAccountByCustomerId(customerId: number) {
  return this.http.get<Account>(
    `${environment.apiBaseUrl}/accounts/viewAccountByCustomer/${customerId}`
  );
}
}

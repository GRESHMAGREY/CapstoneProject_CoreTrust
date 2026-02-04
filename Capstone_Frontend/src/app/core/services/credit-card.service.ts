import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environments';
import { Observable } from 'rxjs';
import { CreditCard } from '../../shared/models/credit-card.model';

@Injectable({ providedIn: 'root' })
export class CreditCardService {

  private baseUrl = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  getCardsByUser(customerId: number): Observable<CreditCard[]> {
    return this.http.get<CreditCard[]>(
      `${this.baseUrl}/creditcard/viewCardsByUser/${customerId}`
    );
  }
  applyCreditCard(card: CreditCard): Observable<CreditCard> {
    return this.http.post<CreditCard>(
      `${this.baseUrl}/creditcard/applyCreditCard`,
      card
    );
  }
}

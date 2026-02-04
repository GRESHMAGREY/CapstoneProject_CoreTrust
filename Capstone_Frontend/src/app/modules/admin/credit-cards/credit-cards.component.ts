import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';
 
@Component({
  selector: 'app-admin-credit-cards',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './credit-cards.component.html',
  styleUrl: './credit-cards.component.css'
})
export class CreditCardsComponent implements OnInit {
 
  cards: any[] = [];
  loading = true;
 
  constructor(private http: HttpClient) {}
 
  ngOnInit(): void {
    this.loadCards();
  }
 
  loadCards(): void {
    this.http.get<any[]>(`${environment.apiBaseUrl}/admin/creditcard/all`)
      .subscribe({
        next: data => {
          this.cards = data;
          this.loading = false;
        },
        error: err => {
          console.error('Error loading credit cards', err);
          this.loading = false;
        }
      });
  }
 
  updateStatus(cardId: number, status: string): void {
    this.http.put(
      `${environment.apiBaseUrl}/admin/creditcard/updateStatus/${cardId}?status=${status}`,
      {}
    ).subscribe({
      next: () => {
        alert(`Credit Card ${status}`);
        this.loadCards();
      },
      error: () => alert('Status update failed')
    });
  }
}
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { environment } from '../../../../environments/environments';
import { BranchService } from '../../../core/services/branch.service';
import { Branch } from '../../../shared/models/branch.model';

@Component({
  selector: 'app-admin-accounts',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './accounts.component.html',
  styleUrl: './accounts.component.css'
})
export class AdminAccountsComponent implements OnInit {

  accounts: any[] = [];
  branches: Branch[] = [];
  loading = true;

  constructor(
    private http: HttpClient,
    private branchService: BranchService
  ) {}

  ngOnInit(): void {
    this.loadAccounts();
    this.loadBranches();
  }

  loadAccounts(): void {
    this.http.get<any[]>(`${environment.apiBaseUrl}/admin/accounts/all`)
      .subscribe({
        next: data => {
          this.accounts = data;
          this.loading = false;
          console.log('Accounts from backend:', data);
        },
        error: err => {
          console.error('Error loading accounts', err);
          this.loading = false;
        }
      });
  }

  loadBranches(): void {
    this.branchService.getBranches().subscribe({
      next: data => {
        this.branches = data;
        this.accounts = [...this.accounts];
      },
      error: err => console.error('Error loading branches', err)
    });
  }

  getBranchName(branchId: number): string {
    if (!branchId || this.branches.length === 0) {
      return '-';
    }
    const branch = this.branches.find(b => b.branchId === branchId);
    return branch
      ? `${branch.branchName}, ${branch.branchAddress}`
      : '-';
  }

  approve(accountId: number): void {
    this.http.put(
      `${environment.apiBaseUrl}/admin/accounts/approve/${accountId}`,
      {}
    ).subscribe({
      next: () => {
        alert('Account approved');
        this.loadAccounts();
      },
      error: () => alert('Approval failed')
    });
  }

  reject(accountId: number): void {
    this.http.put(
      `${environment.apiBaseUrl}/admin/accounts/reject/${accountId}`,
      {}
    ).subscribe({
      next: () => {
        alert('Account rejected');
        this.loadAccounts();
      },
      error: () => alert('Rejection failed')
    });
  }
}



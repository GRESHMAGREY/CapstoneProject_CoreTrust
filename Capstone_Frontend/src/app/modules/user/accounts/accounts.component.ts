import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { AccountService } from '../../../core/services/account.service';
import { BranchService } from '../../../core/services/branch.service';
import { Account } from '../../../shared/models/account.model';
import { Branch } from '../../../shared/models/branch.model';
 
@Component({
  selector: 'app-user-accounts',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './accounts.component.html',
  styleUrl: './accounts.component.css'
})
export class AccountsComponent implements OnInit {
 
  userId = Number(localStorage.getItem('userId'));
 
  account: Account | null = null;
  branches: Branch[] = [];
  loading = true;
  message = '';
 
  // form fields
  fullName = '';
  email = '';
  gender = '';
  panNumber = '';
  mobile = '';
  accountType = '';
  branchId: number | null = null;
 
  // 🔥 ADDED
  dateOfBirth = '';
  selfDeclaration = false;
 
  // 🔥 VALIDATIONS
  panRegex = /^[A-Z]{5}[0-9]{4}[A-Z]{1}$/;
  mobileRegex = /^[6-9][0-9]{9}$/;
  emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
 
  constructor(
    private accountService: AccountService,
    private branchService: BranchService
  ) {}
 
  ngOnInit(): void {
    this.loadAccount();
    this.loadBranches();
  }
 
  loadAccount(): void {
    this.accountService.getAccountByCustomerId(this.userId).subscribe({
      next: data => {
        this.account = data;
        this.loading = false;
      },
      error: () => {
        this.account = null;
        this.loading = false;
      }
    });
  }
 
  loadBranches(): void {
    this.branchService.getBranches().subscribe({
      next: data => this.branches = data
    });
  }
 
  getBranchName(branchId: number | null): string {
  if (!branchId) return 'N/A';
  const branch = this.branches.find(b => b.branchId === branchId);
  return branch ? `${branch.branchName} - ${branch.branchAddress}` : 'N/A';
}
  openAccount(): void {
 
    if (
      !this.fullName ||
      !this.email ||
      !this.gender ||
      !this.panNumber ||
      !this.mobile ||
      !this.accountType ||
      !this.branchId ||
      !this.dateOfBirth
    ) {
      this.message = 'Please fill all fields';
      return;
    }
 
    if (!this.emailRegex.test(this.email)) {
      this.message = 'Invalid email format';
      return;
    }
 
    if (!this.panRegex.test(this.panNumber)) {
      this.message = 'Invalid PAN format';
      return;
    }
 
    if (!this.mobileRegex.test(this.mobile)) {
      this.message = 'Invalid mobile number';
      return;
    }
 
    if (!this.selfDeclaration) {
      this.message = 'You must accept self declaration';
      return;
    }
 
    const payload: Account = {
      fullName: this.fullName,
      email: this.email,
      gender: this.gender,
      panNumber: this.panNumber,
      mobile: this.mobile,
      accountType: this.accountType,
      branchId: this.branchId,
      customerId: this.userId,
       dateOfBirth: this.dateOfBirth,
      selfDeclaration: this.selfDeclaration
    };
 
    this.accountService.openAccount(payload).subscribe({
      next: data => {
        this.account = data;
        this.message =
          'Account opened successfully. Waiting for admin approval.';
      },
      error: () => {
        this.message = 'Failed to open account';
      }
    });
  }
}
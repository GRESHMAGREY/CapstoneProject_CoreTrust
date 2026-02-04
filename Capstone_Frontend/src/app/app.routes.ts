import { Routes } from '@angular/router';

// ADMIN COMPONENTS
import { AdminAccountsComponent } from './modules/admin/accounts/accounts.component';
import { LoansComponent } from './modules/admin/loans/loans.component';
import { CreditCardsComponent } from './modules/admin/credit-cards/credit-cards.component';
import { ComplaintsComponent } from './modules/admin/complaints/complaints.component';
import { UsersComponent } from './modules/admin/users/users.component';

import { ProfileComponent as AdminProfile } from './modules/admin/profile/profile.component';

// AUTH
import { LoginComponent } from './modules/auth/login/login.component';
import { RegisterComponent } from './modules/auth/register/register.component';
import { AdminRegisterComponent } from './modules/auth/admin-register/admin-register.component';

// USER COMPONENTS
import { DashboardComponent as UserDashboard } from './modules/user/dashboard/dashboard.component';
import { AccountsComponent as UserAccounts } from './modules/user/accounts/accounts.component';
import { LoansComponent as UserLoans } from './modules/user/loans/loans.component';
import { CreditCardsComponent as UserCreditCards } from './modules/user/credit-cards/credit-cards.component';
import { ComplaintsComponent as UserComplaints } from './modules/user/complaints/complaints.component';
import { ProfileComponent as UserProfile } from './modules/user/profile/profile.component';

//  INVESTMENTS COMPONENTS
import { InvestmentComponent as UserInvestments } from './modules/user/investment/investment.component';


// GUARDS
import { authGuard } from './core/guards/auth.guard';
import { adminGuard } from './core/guards/admin.guard';
import { LandingComponent } from './modules/public/landing/landing.component';

export const routes: Routes = [

  // LANDING PAGE
  { path: '', component: LandingComponent },

  // AUTH
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'admin-register', component: AdminRegisterComponent },

  // USER ROUTES
  {
    path: 'user',
    canActivate: [authGuard],
    children: [
      { path: 'dashboard', component: UserDashboard },
      { path: 'profile', component: UserProfile },
      { path: 'accounts', component: UserAccounts },
      { path: 'loans', component: UserLoans },
      { path: 'credit-cards', component: UserCreditCards },
      { path: 'investments', component: UserInvestments }, 
      { path: 'complaints', component: UserComplaints }
    ]
  },

  // ADMIN ROUTES
  {
    path: 'admin',
    canActivate: [authGuard, adminGuard],
    children: [

      { path: 'users', component: UsersComponent },
      { path: 'accounts', component: AdminAccountsComponent },
      { path: 'loans', component: LoansComponent },
      { path: 'credit-cards', component: CreditCardsComponent },
      { path: 'complaints', component: ComplaintsComponent },
      { path: 'profile', component: AdminProfile }
    ]
  }
];

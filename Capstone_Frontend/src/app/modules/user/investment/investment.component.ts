import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../../environments/environments';
 
@Component({
  selector: 'app-investment',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './investment.component.html',
  styleUrl: './investment.component.css'
})
export class InvestmentComponent implements OnInit {
 
  userId = Number(localStorage.getItem('userId'));
 
  investments: string[] = [];
  loading = true;
  creditScoreLabel = '';
  hasSuggestions = true;
  selectedPlan: any = null;
  investmentPlans: any[] = [
    {
      title: 'Balanced Mutual Funds',
      risk: 'Moderate',
      horizon: '3–5 years',
      returns: '10% – 12% yearly (approx)',
      sip: '₹2000 – ₹5000/month',
      allocation: ['60% Equity Funds', '40% Debt Funds'],
      points: [
        'Less risk than pure equity',
        'Better returns than FD',
        'Suitable for long-term wealth building'
      ]
    },
    {
      title: 'Debt Mutual Funds',
      risk: 'Low',
      horizon: '1–3 years',
      returns: '6% – 8% yearly (approx)',
      sip: '₹1000 – ₹3000/month',
      allocation: ['Mostly bonds & government securities'],
      points: [
        'Stable returns with low risk',
        'Better than savings account',
        'Good for short-term goals'
      ]
    },
    {
      title: 'Index Funds',
      risk: 'Moderate to High',
      horizon: '5–10 years',
      returns: '12% – 15% yearly (approx)',
      sip: '₹3000 – ₹8000/month',
      allocation: ['Tracks NIFTY / SENSEX'],
      points: [
        'Low cost and passive investing',
        'Long-term consistent growth',
        'Best for wealth creation'
      ]
    },
    {
      title: 'Systematic Investment Plan (SIP)',
      risk: 'Depends on fund',
      horizon: '3+ years',
      returns: '10% – 14% yearly (approx)',
      sip: '₹500 – ₹5000/month',
      allocation: ['Monthly auto-investment'],
      points: [
        'Disciplined investing habit',
        'No need to time the market',
        'Perfect for salaried people'
      ]
    },
 
    {
      title: 'Savings Account',
      risk: 'Very Low',
      horizon: 'Anytime',
      returns: '2% – 4% yearly (approx)',
      sip: 'No SIP required',
      allocation: ['Keep emergency fund here'],
      points: [
        'Safe and liquid money',
        'Best for emergency savings',
        'Instant withdrawal anytime'
      ]
    },
    {
      title: 'Fixed Deposit',
      risk: 'Low',
      horizon: '1–5 years',
      returns: '6% – 8% yearly (approx)',
      sip: 'One-time deposit',
      allocation: ['Lump sum investment'],
      points: [
        'Guaranteed returns',
        'No market risk',
        'Good for stable savings'
      ]
    },
    {
      title: 'Recurring Deposit',
      risk: 'Low',
      horizon: '6 months – 5 years',
      returns: '5% – 7% yearly (approx)',
      sip: 'Monthly deposit',
      allocation: ['Monthly fixed saving'],
      points: [
        'Safe monthly saving habit',
        'Better than keeping cash idle',
        'Good for small goals'
      ]
    },
    {
      title: 'Government Bonds',
      risk: 'Low',
      horizon: '3–10 years',
      returns: '6% – 8% yearly (approx)',
      sip: 'Depends on scheme',
      allocation: ['Safe long-term debt'],
      points: [
        'Government-backed safety',
        'Stable interest income',
        'Good for long-term security'
      ]
    }
  ];
 
  constructor(private http: HttpClient) {}
 
  ngOnInit(): void {
    this.loadInvestments();
  }
 
  loadInvestments() {
    this.http.get<string[]>(
      `${environment.apiBaseUrl}/investment/viewInvestmentSuggestions/${this.userId}`
    ).subscribe({
      next: data => {
        this.investments = data || [];
        this.hasSuggestions = this.investments.length > 0;
        this.setCreditLabel();
        this.loading = false;
      },
      error: () => {
        this.investments = [
          'Savings Account',
          'Fixed Deposit',
          'Recurring Deposit',
          'Government Bonds'
        ];
        this.creditScoreLabel = 'Based on your profile';
        this.loading = false;
      }
    });
  }
 
  setCreditLabel() {
    if (this.investments.includes('Savings Account')) {
      this.creditScoreLabel = 'Low Risk Profile';
    } else if (this.investments.includes('Balanced Mutual Funds')) {
      this.creditScoreLabel = 'Moderate Risk Profile';
    } else {
      this.creditScoreLabel = 'High Growth Profile';
    }
  }
   openPlan(invName: string) {
    const plan = this.investmentPlans.find(p => p.title === invName);
     this.selectedPlan = plan || {
      title: invName,
      risk: 'Moderate',
      horizon: '3–5 years',
      returns: 'Returns vary based on market',
      sip: '₹1000+ recommended',
      allocation: ['Diversified portfolio recommended'],
      points: [
        'Investment based on your profile',
        'Returns depend on market conditions',
        'Consider long-term growth'
      ]
    };
  }
   closePlan() {
    this.selectedPlan = null;
  }
 
  onOverlayClick(event: MouseEvent) {
    const target = event.target as HTMLElement;
    if (target.classList.contains('modal-overlay')) {
      this.closePlan();
    }
  }
}
export interface CreditCard {
  cardId: number;
  cardType: string;
  issuedCardType: string;   // 🔥 ADDED
  creditScore: number;      // 🔥 ADDED
  creditLimit: number;
  customerId: number;
  accountId: number;        // 🔥 ADDED
  monthlyIncome: number;    // 🔥 ADDED
  occupationType: string;   // 🔥 ADDED
  status: string;
}

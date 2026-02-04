export interface Account {
  accountId?: number;
 
  
  accountNumber?: string;
 
  fullName: string;
  email: string;
  gender: string;
  panNumber: string;
  mobile: string;
  accountType: string;
  branchId: number;
  customerId: number;
  status?: string;
 
  dateOfBirth?: string;
  selfDeclaration?: boolean;
}

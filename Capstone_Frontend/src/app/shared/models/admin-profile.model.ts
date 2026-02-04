import { User } from './user.model';

export interface AdminProfile {
  adminId: number;
  user: User;
  fullName: string;
  email: string;
  phoneNumber: string;
  address: string;
}

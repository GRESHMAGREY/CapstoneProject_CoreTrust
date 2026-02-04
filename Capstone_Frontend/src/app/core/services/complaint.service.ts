import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environments';
import { Observable } from 'rxjs';
import { Complaint } from '../../shared/models/complaint.model';

@Injectable({ providedIn: 'root' })
export class ComplaintService {

  private baseUrl = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  createComplaint(complaint: Complaint): Observable<Complaint> {
    return this.http.post<Complaint>(
      `${this.baseUrl}/complaints`,
      complaint
    );
  }
  getUserComplaints(userId: number): Observable<Complaint[]> {
    return this.http.get<Complaint[]>(
      `${this.baseUrl}/complaints/user/${userId}`
    );
  }
}

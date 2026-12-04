import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { Lead, LeadStatus, LoginResponse, Page } from './models';

@Injectable({providedIn:'root'})
export class ApiService {
  private http=inject(HttpClient); private base=environment.apiUrl;
  contact(data:unknown){return this.http.post(`${this.base}/contact`,data);}
  login(email:string,password:string){return this.http.post<LoginResponse>(`${this.base}/auth/login`,{email,password});}
  leads(page:number,size:number,status:string,search:string){let params=new HttpParams().set('page',page).set('size',size);if(status)params=params.set('status',status);if(search)params=params.set('search',search);return this.http.get<Page<Lead>>(`${this.base}/admin/leads`,{params});}
  summary(){return this.http.get<Record<string,number>>(`${this.base}/admin/dashboard/summary`);}
  updateStatus(id:number,status:LeadStatus){return this.http.patch<Lead>(`${this.base}/admin/leads/${id}/status`,{status});}
  deleteLead(id:number){return this.http.delete(`${this.base}/admin/leads/${id}`);}
}

export type LeadStatus = 'NEW' | 'CONTACTED' | 'IN_PROGRESS' | 'CLOSED';
export interface Lead { id:number; name:string; email:string; company:string|null; subject:string; message:string; status:LeadStatus; createdAt:string; updatedAt:string; }
export interface Page<T> { content:T[]; totalElements:number; totalPages:number; number:number; size:number; }
export interface LoginResponse { token:string; email:string; expiresIn:number; }

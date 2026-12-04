import { HttpInterceptorFn } from '@angular/common/http';
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('nova_admin_token');
  return next(token && req.url.includes('/api/admin/') ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } }) : req);
};

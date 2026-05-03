import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authReq = req.clone({
    withCredentials: true // 👈 CRITICAL: This sends your Session Cookie to Spring
  });
  return next(authReq);
};

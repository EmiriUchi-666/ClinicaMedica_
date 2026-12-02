import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpInterceptorFn } from '@angular/common/http';
import { Router, CanActivateFn } from '@angular/router';
import { catchError, finalize, tap, throwError } from 'rxjs';
import { API } from './api';
export type Rol='ADMIN'|'MEDICO'|'USUARIO';
export interface Sesion {token:string;username:string;rol:Rol}
@Injectable({providedIn:'root'}) export class AuthService {
 private http=inject(HttpClient);private router=inject(Router);
 readonly sesion=signal<Sesion|null>(this.restaurar());
 private restaurar():Sesion|null {try{return JSON.parse(sessionStorage.getItem('medinova')||'null');}catch{return null;}}
 login(username:string,password:string){return this.http.post<Sesion>(`${API}/auth/login`,{username,password}).pipe(tap(s=>{sessionStorage.setItem('medinova',JSON.stringify(s));this.sesion.set(s);}));}
 tiene(roles:Rol[]){return !!this.sesion()&&roles.includes(this.sesion()!.rol);}
 limpiar(){sessionStorage.removeItem('medinova');this.sesion.set(null);void this.router.navigateByUrl('/login');}
 logout(){this.http.post<void>(`${API}/auth/logout`,{}).pipe(finalize(()=>this.limpiar())).subscribe({error:()=>{}});}
}
export const authInterceptor:HttpInterceptorFn=(req,next)=>{
 const auth=inject(AuthService);const token=auth.sesion()?.token;
 const apiRequest=req.url.startsWith(API+'/');
 const request=apiRequest&&token?req.clone({setHeaders:{Authorization:`Bearer ${token}`}}):req;
 return next(request).pipe(catchError(e=>{if(apiRequest&&e.status===401&&!req.url.endsWith('/auth/login')&&auth.sesion())auth.limpiar();return throwError(()=>e);}));
};
export const authGuard:CanActivateFn=()=>{const auth=inject(AuthService);return auth.sesion()?true:inject(Router).createUrlTree(['/login']);};
export const roleGuard:CanActivateFn=route=>{const auth=inject(AuthService);return auth.tiene(route.data['roles'] as Rol[])?true:inject(Router).createUrlTree(['/dashboard']);};

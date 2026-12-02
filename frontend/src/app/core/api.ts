import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
export const API='http://localhost:8080/api';
export interface Registro {id:number; [key:string]: string|number|undefined}
export function errorMensaje(e:unknown):string {
 if(e instanceof HttpErrorResponse){if(e.status===0)return 'No se pudo conectar con el servidor. Revisa Spring Boot y MySQL.';const campos=e.error?.campos;if(campos)return e.error.mensaje+' '+Object.entries(campos).map(([k,v])=>`${k}: ${v}`).join(' · ');return e.error?.mensaje || `Error del servidor (${e.status}).`;}
 return 'Ocurrió un error inesperado.';
}
@Injectable({providedIn:'root'}) export class ApiService {
 private http=inject(HttpClient);
 listar(modulo:string,q=''){return this.http.get<Registro[]>(`${API}/${modulo}`,{params:{q}});}
 obtener(modulo:string,id:number){return this.http.get<Registro>(`${API}/${modulo}/${id}`);}
 guardar(modulo:string,datos:Record<string,unknown>,id?:number){return id?this.http.put<Registro>(`${API}/${modulo}/${id}`,datos):this.http.post<Registro>(`${API}/${modulo}`,datos);}
 eliminar(modulo:string,id:number){return this.http.delete<void>(`${API}/${modulo}/${id}`);}
 estado(id:number,estado:string){return this.http.patch<Registro>(`${API}/citas/${id}/estado`,{estado});}
 dashboard(){return this.http.get<Record<string,number>>(`${API}/dashboard`);}
}

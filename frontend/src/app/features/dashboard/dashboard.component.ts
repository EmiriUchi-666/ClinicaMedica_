import { Component,OnInit,inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ApiService,errorMensaje,Registro } from '../../core/api';import { AuthService } from '../../core/auth';
@Component({selector:'app-dashboard',standalone:true,imports:[RouterLink],templateUrl:'./dashboard.component.html'}) export class DashboardComponent implements OnInit {
 private api=inject(ApiService);auth=inject(AuthService);data:Record<string,number>={};citas:Registro[]=[];error='';loading=true;
 metrics=[{key:'pacientes',label:'Pacientes',icon:'♙',path:'pacientes'},{key:'medicos',label:'Médicos',icon:'✚',path:'medicos'},{key:'citas',label:'Citas médicas',icon:'▣',path:'citas'},{key:'formulas',label:'Fórmulas magistrales',icon:'✳',path:'formulas'}];
 ngOnInit(){this.api.dashboard().subscribe({next:r=>{this.data=r;this.loading=false;},error:e=>{this.error=errorMensaje(e);this.loading=false;}});if(this.auth.tiene(['ADMIN','MEDICO']))this.api.listar('citas').subscribe({next:r=>this.citas=r.filter(x=>x['estado']==='PROGRAMADA').sort((a,b)=>String(a['fechaHora']).localeCompare(String(b['fechaHora']))).slice(0,5),error:e=>this.error=errorMensaje(e)});}
 fecha(value:unknown){return String(value??'').replace('T',' ').slice(0,16);}
}

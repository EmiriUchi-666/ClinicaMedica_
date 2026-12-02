import { Component,inject } from '@angular/core';
import { RouterLink,RouterLinkActive,RouterOutlet } from '@angular/router';
import { AuthService } from '../core/auth';
@Component({selector:'app-shell',standalone:true,imports:[RouterLink,RouterLinkActive,RouterOutlet],templateUrl:'./shell.component.html'}) export class ShellComponent {
 auth=inject(AuthService); menu=false;
 links=[{path:'dashboard',icon:'▦',text:'Resumen'},{path:'pacientes',icon:'♙',text:'Pacientes'},{path:'medicos',icon:'✚',text:'Médicos'},{path:'citas',icon:'▣',text:'Citas médicas'},{path:'formulas',icon:'✳',text:'Fórmulas magistrales'}];
 visible(path:string){return path==='dashboard'||path==='formulas'||this.auth.tiene(['ADMIN','MEDICO']);}
}

import { Routes } from '@angular/router';
import { authGuard,roleGuard } from './core/auth';
import { LoginComponent } from './features/login/login.component';
import { ShellComponent } from './layout/shell.component';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { GestionComponent } from './features/gestion/gestion.component';
export const routes:Routes=[{path:'login',component:LoginComponent},{path:'',component:ShellComponent,canActivate:[authGuard],children:[
 {path:'dashboard',component:DashboardComponent},
 {path:'pacientes',component:GestionComponent,canActivate:[roleGuard],data:{modulo:'pacientes',roles:['ADMIN','MEDICO']}},
 {path:'medicos',component:GestionComponent,canActivate:[roleGuard],data:{modulo:'medicos',roles:['ADMIN','MEDICO']}},
 {path:'citas',component:GestionComponent,canActivate:[roleGuard],data:{modulo:'citas',roles:['ADMIN','MEDICO']}},
 {path:'formulas',component:GestionComponent,canActivate:[roleGuard],data:{modulo:'formulas',roles:['ADMIN','MEDICO','USUARIO']}},
 {path:'',pathMatch:'full',redirectTo:'dashboard'}]},{path:'**',redirectTo:'dashboard'}];

import { Component,inject } from '@angular/core';
import { FormBuilder,ReactiveFormsModule,Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/auth';import { errorMensaje } from '../../core/api';
@Component({selector:'app-login',standalone:true,imports:[ReactiveFormsModule],templateUrl:'./login.component.html'}) export class LoginComponent {
 private fb=inject(FormBuilder);private auth=inject(AuthService);private router=inject(Router);
 form=this.fb.nonNullable.group({username:['',[Validators.required,Validators.maxLength(60)]],password:['',[Validators.required,Validators.maxLength(72)]]});
 error='';busy=false;show=false;
 entrar(){if(this.form.invalid){this.form.markAllAsTouched();return;}this.busy=true;this.error='';const {username,password}=this.form.getRawValue();this.auth.login(username,password).subscribe({next:()=>{this.busy=false;void this.router.navigateByUrl('/dashboard');},error:e=>{this.busy=false;this.error=errorMensaje(e);}});}
}

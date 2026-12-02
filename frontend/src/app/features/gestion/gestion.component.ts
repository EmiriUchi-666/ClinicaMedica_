import { Component,OnInit,OnDestroy,inject } from '@angular/core';
import { FormsModule } from '@angular/forms';import { ActivatedRoute } from '@angular/router';
import { Subscription,forkJoin } from 'rxjs';
import { ApiService,Registro,errorMensaje } from '../../core/api';import { AuthService } from '../../core/auth';
import { ESQUEMAS,Config } from './esquemas';import { FormularioComponent } from './formulario.component';
@Component({selector:'app-gestion',standalone:true,imports:[FormsModule,FormularioComponent],templateUrl:'./gestion.component.html'}) export class GestionComponent implements OnInit,OnDestroy {
 private api=inject(ApiService);private route=inject(ActivatedRoute);auth=inject(AuthService);private sub?:Subscription;private listado?:Subscription;private referencias?:Subscription;
 modulo='pacientes';config:Config=ESQUEMAS['pacientes'];registros:Registro[]=[];pacientes:Registro[]=[];medicos:Registro[]=[];query='';loading=true;busy=false;modal=false;editando:Registro|null=null;error='';formError='';success='';filtroEstado='';
 ngOnInit(){this.sub=this.route.data.subscribe(d=>{this.modulo=d['modulo'];this.config=ESQUEMAS[this.modulo];this.query='';this.error='';this.success='';this.modal=false;this.filtroEstado='';this.registros=[];this.pacientes=[];this.medicos=[];this.cargar();this.referencias?.unsubscribe();if(this.modulo==='citas')this.referencias=forkJoin({p:this.api.listar('pacientes'),m:this.api.listar('medicos')}).subscribe({next:r=>{this.pacientes=r.p;this.medicos=r.m;},error:e=>this.error=errorMensaje(e)});});}
 ngOnDestroy(){this.sub?.unsubscribe();this.listado?.unsubscribe();this.referencias?.unsubscribe();}
 get canWrite(){return this.auth.tiene(['ADMIN'])||(['citas','formulas'].includes(this.modulo)&&this.auth.tiene(['MEDICO']));}
 get visibles(){return this.filtroEstado?this.registros.filter(x=>x['estado']===this.filtroEstado):this.registros;}
 cargar(){this.listado?.unsubscribe();this.loading=true;this.error='';this.listado=this.api.listar(this.modulo,this.query.trim()).subscribe({next:r=>{this.registros=r;this.loading=false;},error:e=>{this.error=errorMensaje(e);this.loading=false;}});}
 abrir(r:Registro|null=null){this.editando=r;this.formError='';this.modal=true;}
 cerrar(){this.modal=false;this.editando=null;this.formError='';}
 guardar(data:Record<string,unknown>){this.busy=true;this.formError='';this.api.guardar(this.modulo,data,this.editando?.id).subscribe({next:()=>{this.busy=false;this.success=this.editando?'Registro actualizado correctamente.':'Registro creado correctamente.';this.cerrar();this.cargar();},error:e=>{this.busy=false;this.formError=errorMensaje(e);}});}
 eliminar(r:Registro){if(!confirm('¿Eliminar este registro? Esta acción no se puede deshacer.'))return;this.busy=true;this.api.eliminar(this.modulo,r.id).subscribe({next:()=>{this.busy=false;this.success='Registro eliminado.';this.cargar();},error:e=>{this.busy=false;this.error=errorMensaje(e);}});}
 estado(r:Registro,estado:string){if(!confirm(estado==='ATENDIDA'?'¿Marcar la cita como atendida?':'¿Cancelar esta cita?'))return;this.busy=true;this.api.estado(r.id,estado).subscribe({next:()=>{this.busy=false;this.success='Estado de la cita actualizado.';this.cargar();},error:e=>{this.busy=false;this.error=errorMensaje(e);}});}
 valor(r:Registro,key:string){const v=r[key]??'—';return key==='fechaHora'?String(v).replace('T',' ').slice(0,16):v;}
}

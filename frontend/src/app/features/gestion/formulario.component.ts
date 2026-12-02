import { Component,Input,Output,EventEmitter,OnInit } from '@angular/core';
import { FormGroup,FormControl,ReactiveFormsModule } from '@angular/forms';
import { Config,Field } from './esquemas';import { Registro } from '../../core/api';
@Component({selector:'app-formulario',standalone:true,imports:[ReactiveFormsModule],templateUrl:'./formulario.component.html'}) export class FormularioComponent implements OnInit {
 @Input({required:true}) config!:Config; @Input() registro:Registro|null=null; @Input() pacientes:Registro[]=[]; @Input() medicos:Registro[]=[]; @Input() busy=false; @Input() error='';
 @Output() guardar=new EventEmitter<Record<string,unknown>>();@Output() cerrar=new EventEmitter<void>();
 form=new FormGroup<Record<string,FormControl<string|number|null>>>({});
 ngOnInit(){for(const f of this.config.fields){let v=this.registro?.[f.key]??'';if(f.type==='datetime-local')v=String(v).slice(0,16);this.form.addControl(f.key,new FormControl<string|number|null>(v,f.validators));}}
 opciones(f:Field){return f.type==='paciente'?this.pacientes:this.medicos;}
 errorCampo(f:Field){const c=this.form.controls[f.key];if(!c?.touched||!c.invalid)return '';if(c.hasError('required'))return 'Este campo es obligatorio.';if(c.hasError('email'))return 'Ingresa un correo válido.';if(c.hasError('maxlength'))return 'Supera la longitud permitida.';if(c.hasError('turno'))return 'Selecciona :00 o :30.';if(c.hasError('futuro'))return 'Debe ser una fecha futura.';if(c.hasError('fecha'))return 'La fecha no puede ser futura.';return 'Revisa el formato del campo.';}
 enviar(){if(this.form.invalid){this.form.markAllAsTouched();return;}const data:Record<string,unknown>={...this.form.getRawValue()};for(const f of this.config.fields){if(f.type==='paciente'||f.type==='medico')data[f.key]=Number(data[f.key]);else if(typeof data[f.key]==='string')data[f.key]=String(data[f.key]).trim();}this.guardar.emit(data);}
}

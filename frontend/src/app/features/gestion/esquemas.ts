import { AbstractControl, ValidatorFn, Validators } from '@angular/forms';

export interface Field {
  key: string;
  label: string;
  type?: string;
  placeholder?: string;
  validators: ValidatorFn[];
  max?: number;
  options?: string[];
}

export interface Config {
  title: string;
  singular: string;
  description: string;
  icon: string;
  fields: Field[];
  columns: { key: string; label: string }[];
}

const texto = (
  key: string,
  label: string,
  max = 100,
  type = 'text',
  placeholder = ''
): Field => ({
  key,
  label,
  type,
  max,
  placeholder,
  validators: [
    Validators.required,
    Validators.maxLength(max),
    Validators.pattern(/\S/),
  ],
});

const formato = (
  key: string,
  label: string,
  pattern: RegExp,
  max: number,
  placeholder: string
): Field => ({
  key,
  label,
  max,
  placeholder,
  validators: [Validators.required, Validators.pattern(pattern)],
});

const email: Field = {
  key: 'correo',
  label: 'Correo electrónico',
  type: 'email',
  max: 150,
  placeholder: 'nombre@ejemplo.com',
  validators: [
    Validators.required,
    Validators.email,
    Validators.maxLength(150),
  ],
};

const telefono = formato(
  'telefono',
  'Teléfono',
  /^[0-9+ ()-]{7,20}$/,
  20,
  '900 000 000'
);

const nacimiento = (control: AbstractControl) => {
  const hoy = new Date().toLocaleDateString('en-CA', {
    timeZone: 'America/Lima',
  });

  return control.value && String(control.value) > hoy
    ? { fecha: true }
    : null;
};

export const ESQUEMAS: Record<string, Config> = {
  pacientes: {
    title: 'Pacientes',
    singular: 'paciente',
    description: 'Administra la información de los pacientes registrados.',
    icon: '♙',
    fields: [
      formato('dni', 'DNI', /^\d{8}$/, 8, '8 dígitos'),
      texto('nombres', 'Nombres'),
      texto('apellidos', 'Apellidos'),
      {
        key: 'fechaNacimiento',
        label: 'Fecha de nacimiento',
        type: 'date',
        validators: [Validators.required, nacimiento],
      },
      telefono,
      email,
    ],
    columns: [
      { key: 'dni', label: 'DNI' },
      { key: 'nombres', label: 'Nombres' },
      { key: 'apellidos', label: 'Apellidos' },
      { key: 'fechaNacimiento', label: 'Nacimiento' },
      { key: 'telefono', label: 'Teléfono' },
      { key: 'correo', label: 'Correo' },
    ],
  },

  medicos: {
    title: 'Médicos',
    singular: 'médico',
    description: 'Gestiona a los especialistas y sus datos de contacto.',
    icon: '✚',
    fields: [
      formato('cmp', 'Código CMP', /^\d{4,10}$/, 10, 'Código de colegiatura'),
      texto('nombres', 'Nombres'),
      texto('apellidos', 'Apellidos'),
      texto('especialidad', 'Especialidad'),
      email,
      telefono,
    ],
    columns: [
      { key: 'cmp', label: 'CMP' },
      { key: 'nombres', label: 'Nombres' },
      { key: 'apellidos', label: 'Apellidos' },
      { key: 'especialidad', label: 'Especialidad' },
      { key: 'correo', label: 'Correo' },
      { key: 'telefono', label: 'Teléfono' },
    ],
  },

  citas: {
    title: 'Citas médicas',
    singular: 'cita',
    description: 'Programa, reprograma y controla el estado de las consultas.',
    icon: '▣',
    fields: [
      {
        key: 'pacienteId',
        label: 'Paciente',
        type: 'paciente',
        validators: [Validators.required],
      },
      {
        key: 'medicoId',
        label: 'Médico',
        type: 'medico',
        validators: [Validators.required],
      },
      {
        key: 'fechaHora',
        label: 'Fecha y hora (Perú)',
        type: 'datetime-local',
        validators: [
          Validators.required,
          (control: AbstractControl) =>
            control.value && !/T\d{2}:(00|30)(:00)?$/.test(control.value)
              ? { turno: true }
              : null,
          (control: AbstractControl) => {
            const ahora = new Date()
              .toLocaleString('sv-SE', { timeZone: 'America/Lima' })
              .replace(' ', 'T')
              .slice(0, 16);

            return control.value && String(control.value).slice(0, 16) <= ahora
              ? { futuro: true }
              : null;
          },
        ],
      },
      texto('motivo', 'Motivo de consulta', 500, 'textarea', 'Describe el motivo'),
    ],
    columns: [
      { key: 'paciente', label: 'Paciente' },
      { key: 'medico', label: 'Médico' },
      { key: 'fechaHora', label: 'Fecha y hora' },
      { key: 'motivo', label: 'Motivo' },
      { key: 'estado', label: 'Estado' },
    ],
  },

  formulas: {
    title: 'Fórmulas magistrales',
    singular: 'fórmula',
    description: 'Registra y consulta las fórmulas magistrales de la clínica.',
    icon: '✳',
    fields: [
      texto('nombre', 'Nombre de la fórmula', 120),
      texto('formaFarmaceutica', 'Forma farmacéutica', 100, 'text', 'Ej. crema, gel, solución'),
      texto('concentracion', 'Concentración', 100, 'text', 'Unidad y concentración registrada'),
      texto('composicion', 'Composición', 1000, 'textarea', 'Componentes de la fórmula'),
      texto('indicaciones', 'Indicaciones registradas', 1000, 'textarea', 'Información documentada por el profesional'),
    ],
    columns: [
      { key: 'nombre', label: 'Nombre' },
      { key: 'formaFarmaceutica', label: 'Forma' },
      { key: 'concentracion', label: 'Concentración' },
      { key: 'composicion', label: 'Composición' },
      { key: 'indicaciones', label: 'Indicaciones' },
    ],
  },
};

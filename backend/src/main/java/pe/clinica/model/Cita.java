package pe.clinica.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="citas", indexes=@Index(name="idx_cita_agenda",columnList="medico_id,fecha_hora,estado"))
public class Cita {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="paciente_id",nullable=false) private Paciente paciente;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="medico_id",nullable=false) private Medico medico;
 @Column(name="fecha_hora",nullable=false) private LocalDateTime fechaHora;
 @Column(nullable=false,length=500) private String motivo;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private EstadoCita estado=EstadoCita.PROGRAMADA;
 public Long getId(){return id;}
 public Paciente getPaciente(){return paciente;} public void setPaciente(Paciente p){paciente=p;}
 public Medico getMedico(){return medico;} public void setMedico(Medico m){medico=m;}
 public LocalDateTime getFechaHora(){return fechaHora;} public void setFechaHora(LocalDateTime f){fechaHora=f;}
 public String getMotivo(){return motivo;} public void setMotivo(String m){motivo=m;}
 public EstadoCita getEstado(){return estado;} public void setEstado(EstadoCita e){estado=e;}
}

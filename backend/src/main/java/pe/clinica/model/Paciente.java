package pe.clinica.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="pacientes")
public class Paciente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    public Long getId() { return id; }
    @Column(nullable=false,unique=true,length=8)
    private String dni;
    @Column(nullable=false,length=100)
    private String nombres;
    @Column(nullable=false,length=100)
    private String apellidos;
    @Column(nullable=false)
    private LocalDate fechaNacimiento;
    @Column(nullable=false,length=20)
    private String telefono;
    @Column(nullable=false,length=150)
    private String correo;
    public String getDni() { return dni; }
    public void setDni(String value) { this.dni=value; }
    public String getNombres() { return nombres; }
    public void setNombres(String value) { this.nombres=value; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String value) { this.apellidos=value; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate value) { this.fechaNacimiento=value; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String value) { this.telefono=value; }
    public String getCorreo() { return correo; }
    public void setCorreo(String value) { this.correo=value; }
}

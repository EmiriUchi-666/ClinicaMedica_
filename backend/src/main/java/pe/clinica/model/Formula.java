package pe.clinica.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="formulas")
public class Formula {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    public Long getId() { return id; }
    @Column(nullable=false,length=120)
    private String nombre;
    @Column(nullable=false,length=1000)
    private String composicion;
    @Column(nullable=false,length=100)
    private String formaFarmaceutica;
    @Column(nullable=false,length=100)
    private String concentracion;
    @Column(nullable=false,length=1000)
    private String indicaciones;
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre=value; }
    public String getComposicion() { return composicion; }
    public void setComposicion(String value) { this.composicion=value; }
    public String getFormaFarmaceutica() { return formaFarmaceutica; }
    public void setFormaFarmaceutica(String value) { this.formaFarmaceutica=value; }
    public String getConcentracion() { return concentracion; }
    public void setConcentracion(String value) { this.concentracion=value; }
    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String value) { this.indicaciones=value; }
}

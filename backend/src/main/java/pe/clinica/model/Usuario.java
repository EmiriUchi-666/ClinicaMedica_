package pe.clinica.model;
import jakarta.persistence.*;
@Entity @Table(name="usuarios")
public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=60) private String username;
 @Column(nullable=false,length=100) private String password;
 @Column(nullable=false,length=20) private String rol;
 protected Usuario(){} public Usuario(String u,String p,String r){username=u;password=p;rol=r;}
 public String getUsername(){return username;} public String getPassword(){return password;} public String getRol(){return rol;}
}

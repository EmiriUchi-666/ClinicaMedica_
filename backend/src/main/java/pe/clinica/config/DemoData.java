package pe.clinica.config;
import pe.clinica.model.*;
import pe.clinica.repository.*;
import pe.clinica.service.*;
import pe.clinica.dto.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.*;
@Configuration
public class DemoData {
 @Bean @ConditionalOnProperty(name="app.demo.enabled",havingValue="true")
 CommandLineRunner demo(UsuarioRepository u,PasswordEncoder encoder,PacienteRepository p,MedicoRepository m,FormulaRepository f,PacienteService ps,MedicoService ms,FormulaService fs,@Value("${app.demo.password}") String password){return args->{
  for(String role:new String[]{"ADMIN","MEDICO","USUARIO"}){String user=role.toLowerCase(java.util.Locale.ROOT);if(u.findByUsername(user).isEmpty())u.save(new Usuario(user,encoder.encode(password),role));}
  if(p.count()==0){ps.guardar(null,new PacienteRequest("00000001","Valeria","Demo",LocalDate.of(1998,5,14),"900000001","valeria@example.test"));ps.guardar(null,new PacienteRequest("00000002","Gabriel","Demo",LocalDate.of(1989,9,3),"900000002","gabriel@example.test"));}
  if(m.count()==0){ms.guardar(null,new MedicoRequest("00001","Lucía","Demo","Medicina general","lucia@example.test","900000003"));ms.guardar(null,new MedicoRequest("00002","Mateo","Demo","Dermatología","mateo@example.test","900000004"));}
  if(f.count()==0)fs.guardar(null,new FormulaRequest("Fórmula de práctica","Componentes ficticios para demostración","Crema","No aplicable","Registro académico; no utilizar como prescripción."));
 };}
}

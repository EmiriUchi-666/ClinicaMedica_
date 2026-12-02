package pe.clinica.controller;
import pe.clinica.repository.*;
import pe.clinica.model.EstadoCita;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {
 private final PacienteRepository p;private final MedicoRepository m;private final CitaRepository c;private final FormulaRepository f;
 public DashboardController(PacienteRepository p,MedicoRepository m,CitaRepository c,FormulaRepository f){this.p=p;this.m=m;this.c=c;this.f=f;}
 @GetMapping public Map<String,Long> resumen(Authentication a){Map<String,Long> r=new LinkedHashMap<>();r.put("formulas",f.count());if(a.getAuthorities().stream().noneMatch(x->x.getAuthority().equals("ROLE_USUARIO"))){r.put("pacientes",p.count());r.put("medicos",m.count());r.put("citas",c.count());r.put("programadas",c.countByEstado(EstadoCita.PROGRAMADA));r.put("atendidas",c.countByEstado(EstadoCita.ATENDIDA));r.put("canceladas",c.countByEstado(EstadoCita.CANCELADA));}return r;}
}

package pe.clinica.controller;
import pe.clinica.model.Paciente;
import pe.clinica.dto.PacienteRequest;
import pe.clinica.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/pacientes")
public class PacienteController {
    private final PacienteService service;
    public PacienteController(PacienteService service) {this.service=service;}
    @GetMapping public List<Paciente> listar(@RequestParam(defaultValue="") String q) {return service.listar(q);}
    @GetMapping("/{id}") public Paciente obtener(@PathVariable Long id) {return service.obtener(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Paciente crear(@Valid @RequestBody PacienteRequest r) {return service.guardar(null,r);}
    @PutMapping("/{id}") public Paciente editar(@PathVariable Long id,@Valid @RequestBody PacienteRequest r) {return service.guardar(id,r);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable Long id) {service.eliminar(id);}
}

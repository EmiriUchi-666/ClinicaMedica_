package pe.clinica.controller;
import pe.clinica.model.Medico;
import pe.clinica.dto.MedicoRequest;
import pe.clinica.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/medicos")
public class MedicoController {
    private final MedicoService service;
    public MedicoController(MedicoService service) {this.service=service;}
    @GetMapping public List<Medico> listar(@RequestParam(defaultValue="") String q) {return service.listar(q);}
    @GetMapping("/{id}") public Medico obtener(@PathVariable Long id) {return service.obtener(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Medico crear(@Valid @RequestBody MedicoRequest r) {return service.guardar(null,r);}
    @PutMapping("/{id}") public Medico editar(@PathVariable Long id,@Valid @RequestBody MedicoRequest r) {return service.guardar(id,r);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable Long id) {service.eliminar(id);}
}

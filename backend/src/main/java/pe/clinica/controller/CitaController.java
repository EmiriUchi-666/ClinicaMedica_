package pe.clinica.controller;
import pe.clinica.dto.*;
import pe.clinica.model.EstadoCita;
import pe.clinica.service.CitaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/citas")
public class CitaController {
 private final CitaService service; public CitaController(CitaService s){service=s;}
 public record EstadoRequest(@NotNull EstadoCita estado){}
 @GetMapping public List<CitaResponse> listar(@RequestParam(defaultValue="") String q){return service.listar(q);}
 @GetMapping("/{id}") public CitaResponse obtener(@PathVariable Long id){return service.obtener(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CitaResponse crear(@Valid @RequestBody CitaRequest r){return service.guardar(null,r);}
 @PutMapping("/{id}") public CitaResponse editar(@PathVariable Long id,@Valid @RequestBody CitaRequest r){return service.guardar(id,r);}
 @PatchMapping("/{id}/estado") public CitaResponse estado(@PathVariable Long id,@Valid @RequestBody EstadoRequest r){return service.cambiarEstado(id,r.estado());}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable Long id){service.eliminar(id);}
}

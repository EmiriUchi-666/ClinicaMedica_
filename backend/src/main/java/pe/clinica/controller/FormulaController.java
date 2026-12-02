package pe.clinica.controller;
import pe.clinica.model.Formula;
import pe.clinica.dto.FormulaRequest;
import pe.clinica.service.FormulaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/formulas")
public class FormulaController {
    private final FormulaService service;
    public FormulaController(FormulaService service) {this.service=service;}
    @GetMapping public List<Formula> listar(@RequestParam(defaultValue="") String q) {return service.listar(q);}
    @GetMapping("/{id}") public Formula obtener(@PathVariable Long id) {return service.obtener(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Formula crear(@Valid @RequestBody FormulaRequest r) {return service.guardar(null,r);}
    @PutMapping("/{id}") public Formula editar(@PathVariable Long id,@Valid @RequestBody FormulaRequest r) {return service.guardar(id,r);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable Long id) {service.eliminar(id);}
}

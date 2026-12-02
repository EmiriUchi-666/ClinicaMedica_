package pe.clinica.service;
import pe.clinica.model.Formula;
import pe.clinica.dto.FormulaRequest;
import pe.clinica.repository.FormulaRepository;
import pe.clinica.error.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional(readOnly=true)
public class FormulaService {
    private final FormulaRepository repo;
    public FormulaService(FormulaRepository repo) {this.repo=repo;}
    public List<Formula> listar(String q) {return repo.buscar(q.strip());}
    public Formula obtener(Long id) {return repo.findById(id).orElseThrow(()->ApiException.notFound("Registro no encontrado."));}
    @Transactional public Formula guardar(Long id,FormulaRequest r) {
        Formula item=id==null?new Formula():obtener(id);

        item.setNombre(r.nombre().strip());
        item.setComposicion(r.composicion().strip());
        item.setFormaFarmaceutica(r.formaFarmaceutica().strip());
        item.setConcentracion(r.concentracion().strip());
        item.setIndicaciones(r.indicaciones().strip());
        return repo.saveAndFlush(item);
    }
    @Transactional public void eliminar(Long id) {repo.delete(obtener(id));repo.flush();}
}

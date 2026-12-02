package pe.clinica.service;
import pe.clinica.model.Medico;
import pe.clinica.dto.MedicoRequest;
import pe.clinica.repository.MedicoRepository;
import pe.clinica.error.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional(readOnly=true)
public class MedicoService {
    private final MedicoRepository repo;
    public MedicoService(MedicoRepository repo) {this.repo=repo;}
    public List<Medico> listar(String q) {return repo.buscar(q.strip());}
    public Medico obtener(Long id) {return repo.findById(id).orElseThrow(()->ApiException.notFound("Registro no encontrado."));}
    @Transactional public Medico guardar(Long id,MedicoRequest r) {
        Medico item=id==null?new Medico():obtener(id);
        if (id == null ? repo.existsByCmp(r.cmp()) : repo.existsByCmpAndIdNot(r.cmp(), id)) throw ApiException.conflict("El CMP ya está registrado.");
        item.setCmp(r.cmp().strip());
        item.setNombres(r.nombres().strip());
        item.setApellidos(r.apellidos().strip());
        item.setEspecialidad(r.especialidad().strip());
        item.setCorreo(r.correo().strip());
        item.setTelefono(r.telefono().strip());
        return repo.saveAndFlush(item);
    }
    @Transactional public void eliminar(Long id) {repo.delete(obtener(id));repo.flush();}
}

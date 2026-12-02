package pe.clinica.service;
import pe.clinica.model.Paciente;
import pe.clinica.dto.PacienteRequest;
import pe.clinica.repository.PacienteRepository;
import pe.clinica.error.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional(readOnly=true)
public class PacienteService {
    private final PacienteRepository repo;
    public PacienteService(PacienteRepository repo) {this.repo=repo;}
    public List<Paciente> listar(String q) {return repo.buscar(q.strip());}
    public Paciente obtener(Long id) {return repo.findById(id).orElseThrow(()->ApiException.notFound("Registro no encontrado."));}
    @Transactional public Paciente guardar(Long id,PacienteRequest r) {
        Paciente item=id==null?new Paciente():obtener(id);
        if (id == null ? repo.existsByDni(r.dni()) : repo.existsByDniAndIdNot(r.dni(), id)) throw ApiException.conflict("El DNI ya está registrado.");
        item.setDni(r.dni().strip());
        item.setNombres(r.nombres().strip());
        item.setApellidos(r.apellidos().strip());
        item.setFechaNacimiento(r.fechaNacimiento());
        item.setTelefono(r.telefono().strip());
        item.setCorreo(r.correo().strip());
        return repo.saveAndFlush(item);
    }
    @Transactional public void eliminar(Long id) {repo.delete(obtener(id));repo.flush();}
}

package pe.clinica.service;
import pe.clinica.dto.*;
import pe.clinica.model.*;
import pe.clinica.repository.*;
import pe.clinica.error.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.List;
@Service @Transactional(readOnly=true)
public class CitaService {
 private final CitaRepository citas; private final PacienteRepository pacientes; private final MedicoRepository medicos;
 public CitaService(CitaRepository c,PacienteRepository p,MedicoRepository m){citas=c;pacientes=p;medicos=m;}
 public List<CitaResponse> listar(String q){return citas.buscar(q.strip()).stream().map(CitaResponse::from).toList();}
 private Cita buscar(Long id){return citas.findById(id).orElseThrow(()->ApiException.notFound("Cita no encontrada."));}
 private Cita bloquear(Long id){return citas.bloquear(id).orElseThrow(()->ApiException.notFound("Cita no encontrada."));}
 public CitaResponse obtener(Long id){return CitaResponse.from(buscar(id));}
 @Transactional(isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED) public CitaResponse guardar(Long id,CitaRequest r){
  if(!r.fechaHora().isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw ApiException.badRequest("La cita debe programarse en una fecha futura.");
  if(r.fechaHora().getSecond()!=0 || r.fechaHora().getNano()!=0 || r.fechaHora().getMinute()%30!=0) throw ApiException.badRequest("Selecciona un turno de 30 minutos (:00 o :30).");
  Medico medico=medicos.bloquear(r.medicoId()).orElseThrow(()->ApiException.notFound("Médico no encontrado."));
  Paciente paciente=pacientes.findById(r.pacienteId()).orElseThrow(()->ApiException.notFound("Paciente no encontrado."));
  Cita cita=id==null?new Cita():bloquear(id);
  if(cita.getEstado()!=EstadoCita.PROGRAMADA) throw ApiException.conflict("Solo se pueden editar citas programadas.");
  if(citas.conflictos(medico.getId(),r.fechaHora(),id==null?0L:id)>0) throw ApiException.conflict("El médico ya tiene una cita en ese turno.");
  cita.setMedico(medico);cita.setPaciente(paciente);cita.setFechaHora(r.fechaHora());cita.setMotivo(r.motivo().strip());
  return CitaResponse.from(citas.saveAndFlush(cita));
 }
 @Transactional public CitaResponse cambiarEstado(Long id,EstadoCita estado){
  Cita c=bloquear(id);
  if(c.getEstado()!=EstadoCita.PROGRAMADA || estado==EstadoCita.PROGRAMADA) throw ApiException.conflict("Solo una cita programada puede atenderse o cancelarse.");
  c.setEstado(estado);return CitaResponse.from(citas.saveAndFlush(c));
 }
 @Transactional public void eliminar(Long id){citas.delete(bloquear(id));citas.flush();}
}

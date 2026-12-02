package pe.clinica.dto;
import pe.clinica.model.*;
import java.time.LocalDateTime;
public record CitaResponse(Long id,Long pacienteId,String paciente,Long medicoId,String medico,LocalDateTime fechaHora,String motivo,EstadoCita estado) {
 public static CitaResponse from(Cita c){return new CitaResponse(c.getId(),c.getPaciente().getId(),c.getPaciente().getNombres()+" "+c.getPaciente().getApellidos(),c.getMedico().getId(),c.getMedico().getNombres()+" "+c.getMedico().getApellidos(),c.getFechaHora(),c.getMotivo(),c.getEstado());}
}

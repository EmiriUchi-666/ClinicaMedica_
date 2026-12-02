package pe.clinica.repository;
import pe.clinica.model.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.time.LocalDateTime;
import java.util.*;
public interface CitaRepository extends JpaRepository<Cita,Long> {
 @Query("select c from Cita c join fetch c.paciente p join fetch c.medico m where lower(concat(p.nombres,' ',p.apellidos)) like lower(concat('%',:q,'%')) or lower(concat(m.nombres,' ',m.apellidos)) like lower(concat('%',:q,'%')) or lower(c.motivo) like lower(concat('%',:q,'%')) order by c.fechaHora desc")
 List<Cita> buscar(@Param("q") String q);
 @Query("select count(c) from Cita c where c.medico.id=:medico and c.fechaHora=:fecha and c.estado<>pe.clinica.model.EstadoCita.CANCELADA and c.id<>:id")
 long conflictos(@Param("medico") Long medico,@Param("fecha") LocalDateTime fecha,@Param("id") Long id);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select c from Cita c where c.id=:id") Optional<Cita> bloquear(@Param("id") Long id);
 long countByEstado(EstadoCita estado);
}

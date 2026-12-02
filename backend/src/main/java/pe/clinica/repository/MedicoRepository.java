package pe.clinica.repository;
import pe.clinica.model.Medico;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface MedicoRepository extends JpaRepository<Medico,Long> {
    @Query("select m from Medico m where lower(m.especialidad) like lower(concat('%', :q, '%')) or lower(concat(m.nombres, ' ', m.apellidos)) like lower(concat('%', :q, '%')) or m.cmp like concat('%', :q, '%') order by m.apellidos")
    List<Medico> buscar(@Param("q") String q);
    boolean existsByCmpAndIdNot(String cmp,Long id);
    boolean existsByCmp(String cmp);
    @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select m from Medico m where m.id = :id")
    Optional<Medico> bloquear(@Param("id") Long id);
}

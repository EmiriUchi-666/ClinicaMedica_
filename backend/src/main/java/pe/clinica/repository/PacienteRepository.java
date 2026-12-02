package pe.clinica.repository;
import pe.clinica.model.Paciente;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface PacienteRepository extends JpaRepository<Paciente,Long> {
    @Query("select p from Paciente p where lower(concat(p.nombres, ' ', p.apellidos)) like lower(concat('%', :q, '%')) or p.dni like concat('%', :q, '%') order by p.apellidos")
    List<Paciente> buscar(@Param("q") String q);
    boolean existsByDniAndIdNot(String dni,Long id);
    boolean existsByDni(String dni);
}

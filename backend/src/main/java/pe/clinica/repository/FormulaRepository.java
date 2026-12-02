package pe.clinica.repository;
import pe.clinica.model.Formula;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface FormulaRepository extends JpaRepository<Formula,Long> {
    @Query("select f from Formula f where lower(f.nombre) like lower(concat('%', :q, '%')) or lower(f.formaFarmaceutica) like lower(concat('%', :q, '%')) order by f.nombre")
    List<Formula> buscar(@Param("q") String q);
}

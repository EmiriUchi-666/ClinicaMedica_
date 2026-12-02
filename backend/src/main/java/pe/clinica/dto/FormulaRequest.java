package pe.clinica.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record FormulaRequest(@NotBlank @Size(max=120) String nombre, @NotBlank @Size(max=1000) String composicion, @NotBlank @Size(max=100) String formaFarmaceutica, @NotBlank @Size(max=100) String concentracion, @NotBlank @Size(max=1000) String indicaciones) {}

package pe.clinica.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record MedicoRequest(@NotBlank @Pattern(regexp="[0-9]{4,10}") String cmp, @NotBlank @Size(max=100) String nombres, @NotBlank @Size(max=100) String apellidos, @NotBlank @Size(max=100) String especialidad, @NotBlank @Email @Size(max=150) String correo, @NotBlank @Pattern(regexp="[0-9+ ()-]{7,20}") String telefono) {}

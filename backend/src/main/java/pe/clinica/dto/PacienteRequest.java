package pe.clinica.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record PacienteRequest(@NotBlank @Pattern(regexp="[0-9]{8}") String dni, @NotBlank @Size(max=100) String nombres, @NotBlank @Size(max=100) String apellidos, @NotNull @PastOrPresent LocalDate fechaNacimiento, @NotBlank @Pattern(regexp="[0-9+ ()-]{7,20}") String telefono, @NotBlank @Email @Size(max=150) String correo) {}

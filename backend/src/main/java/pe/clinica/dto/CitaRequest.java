package pe.clinica.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
public record CitaRequest(@NotNull @Positive Long pacienteId,@NotNull @Positive Long medicoId,@NotNull LocalDateTime fechaHora,@NotBlank @Size(max=500) String motivo) {}

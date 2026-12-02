package pe.clinica.error;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.*;
@RestControllerAdvice
public class ApiErrorHandler {
 @ExceptionHandler(ApiException.class) public ResponseEntity<?> custom(ApiException e){return error(e.status,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException e){
  Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(f->fields.putIfAbsent(f.getField(),f.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("mensaje","Revisa los campos del formulario.","campos",fields));
 }
 @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class}) public ResponseEntity<?> malformed(Exception e){return error(HttpStatus.BAD_REQUEST,"Datos o formato no válidos.");}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<?> integrity(Exception e){return error(HttpStatus.CONFLICT,"No se puede completar la operación: el registro está duplicado o relacionado con una cita.");}
 @ExceptionHandler(AuthenticationException.class) public ResponseEntity<?> auth(Exception e){return error(HttpStatus.UNAUTHORIZED,"Usuario o contraseña incorrectos.");}
 private ResponseEntity<?> error(HttpStatus status,String message){return ResponseEntity.status(status).body(Map.of("mensaje",message));}
}

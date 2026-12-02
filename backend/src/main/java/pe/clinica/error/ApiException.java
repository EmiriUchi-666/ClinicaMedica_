package pe.clinica.error;
import org.springframework.http.HttpStatus;
public class ApiException extends RuntimeException {
 public final HttpStatus status; private ApiException(HttpStatus s,String m){super(m);status=s;}
 public static ApiException notFound(String m){return new ApiException(HttpStatus.NOT_FOUND,m);}
 public static ApiException conflict(String m){return new ApiException(HttpStatus.CONFLICT,m);}
 public static ApiException badRequest(String m){return new ApiException(HttpStatus.BAD_REQUEST,m);}
}

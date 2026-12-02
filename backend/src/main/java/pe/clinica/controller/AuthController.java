package pe.clinica.controller;
import pe.clinica.security.TokenService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthenticationManager manager;private final TokenService tokens;
 public AuthController(AuthenticationManager m,TokenService t){manager=m;tokens=t;}
 public record Login(@NotBlank @Size(max=60) String username,@NotBlank @Size(max=72) String password){}
 private String role(Authentication a){return a.getAuthorities().iterator().next().getAuthority().substring(5);}
 @PostMapping("/login") public Map<String,String> login(@Valid @RequestBody Login r){Authentication a=manager.authenticate(new UsernamePasswordAuthenticationToken(r.username(),r.password()));return Map.of("token",tokens.emitir((UserDetails)a.getPrincipal()),"username",a.getName(),"rol",role(a));}
 @GetMapping("/me") public Map<String,String> me(Authentication a){return Map.of("username",a.getName(),"rol",role(a));}
 @PostMapping("/logout") @ResponseStatus(HttpStatus.NO_CONTENT) public void logout(@RequestHeader("Authorization") String auth){if(auth.startsWith("Bearer "))tokens.revocar(auth.substring(7));}
}

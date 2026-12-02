package pe.clinica.security;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.*;
import java.security.SecureRandom;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class TokenService {
 private record Session(UserDetails user,Instant expires){}
 private final Map<String,Session> sessions=new ConcurrentHashMap<>();
 private final SecureRandom random=new SecureRandom();
 public String emitir(UserDetails user){
  Instant ahora=Instant.now();sessions.entrySet().removeIf(e->!e.getValue().expires().isAfter(ahora));
  byte[] bytes=new byte[32];random.nextBytes(bytes);String token=Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
  sessions.put(token,new Session(user,ahora.plus(Duration.ofHours(8))));return token;
 }
 public Optional<UserDetails> validar(String token){Session s=sessions.get(token);if(s==null)return Optional.empty();if(!s.expires().isAfter(Instant.now())){sessions.remove(token);return Optional.empty();}return Optional.of(s.user());}
 public void revocar(String token){sessions.remove(token);}
}

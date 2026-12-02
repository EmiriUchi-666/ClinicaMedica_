package pe.clinica.security;
import pe.clinica.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;
import java.util.List;
@Configuration @EnableWebSecurity
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService users(UsuarioRepository repo){return name->repo.findByUsername(name).map(u->User.withUsername(u.getUsername()).password(u.getPassword()).roles(u.getRol()).build()).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));}
 @Bean AuthenticationManager authenticationManager(UserDetailsService users,PasswordEncoder encoder){DaoAuthenticationProvider provider=new DaoAuthenticationProvider();provider.setUserDetailsService(users);provider.setPasswordEncoder(encoder);return new ProviderManager(provider);}
 @Bean CorsConfigurationSource corsConfigurationSource(@Value("${app.cors.origin}") String origin){CorsConfiguration c=new CorsConfiguration();c.setAllowedOrigins(List.of(origin));c.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("Authorization","Content-Type"));UrlBasedCorsConfigurationSource source=new UrlBasedCorsConfigurationSource();source.registerCorsConfiguration("/**",c);return source;}
 @Bean SecurityFilterChain filterChain(HttpSecurity http,TokenService tokens)throws Exception{
  return http.cors(c->{}).csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .exceptionHandling(e->e.authenticationEntryPoint((req,res,ex)->{res.setStatus(401);res.setContentType("application/json;charset=UTF-8");res.getWriter().write("{\"mensaje\":\"Inicia sesión para continuar.\"}");}).accessDeniedHandler((req,res,ex)->{res.setStatus(403);res.setContentType("application/json;charset=UTF-8");res.getWriter().write("{\"mensaje\":\"No tienes permisos para esta operación.\"}");}))
   .authorizeHttpRequests(a->a.requestMatchers(HttpMethod.OPTIONS,"/**").permitAll().requestMatchers(HttpMethod.POST,"/api/auth/login").permitAll()
    .requestMatchers("/api/auth/me","/api/auth/logout","/api/dashboard").authenticated()
    .requestMatchers(HttpMethod.GET,"/api/formulas","/api/formulas/**").hasAnyRole("ADMIN","MEDICO","USUARIO")
    .requestMatchers(HttpMethod.GET,"/api/pacientes","/api/pacientes/**","/api/medicos","/api/medicos/**").hasAnyRole("ADMIN","MEDICO")
    .requestMatchers("/api/citas","/api/citas/**","/api/formulas","/api/formulas/**").hasAnyRole("ADMIN","MEDICO")
    .requestMatchers("/api/pacientes","/api/pacientes/**","/api/medicos","/api/medicos/**").hasRole("ADMIN").anyRequest().denyAll())
   .addFilterBefore(new TokenFilter(tokens),UsernamePasswordAuthenticationFilter.class).build();
 }
}

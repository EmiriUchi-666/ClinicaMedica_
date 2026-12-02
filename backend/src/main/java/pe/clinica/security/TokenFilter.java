package pe.clinica.security;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import java.io.IOException;
public class TokenFilter extends OncePerRequestFilter {
 private final TokenService tokens;public TokenFilter(TokenService t){tokens=t;}
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
  String auth=req.getHeader("Authorization");
  if(auth!=null && auth.startsWith("Bearer "))tokens.validar(auth.substring(7)).ifPresent(user->{var context=SecurityContextHolder.createEmptyContext();context.setAuthentication(new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities()));SecurityContextHolder.setContext(context);});
  chain.doFilter(req,res);
 }
}

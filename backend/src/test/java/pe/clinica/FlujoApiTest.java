package pe.clinica;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import java.time.*;
import java.util.Map;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class FlujoApiTest {
 @Autowired MockMvc mvc; @Autowired ObjectMapper json;
 String body(Object data)throws Exception{return json.writeValueAsString(data);}
 String token(String user)throws Exception{
  String result=mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(body(Map.of("username",user,"password","Clinica123!"))))
   .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
  return "Bearer "+json.readTree(result).get("token").asText();
 }
 @Test void rolesYSesion()throws Exception{
  mvc.perform(get("/api/pacientes")).andExpect(status().isUnauthorized());
  mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(body(Map.of("username","admin","password","incorrecta")))).andExpect(status().isUnauthorized());
  String user=token("usuario");
  mvc.perform(get("/api/formulas").header("Authorization",user)).andExpect(status().isOk());
  mvc.perform(get("/api/pacientes").header("Authorization",user)).andExpect(status().isForbidden());
  mvc.perform(post("/api/formulas").header("Authorization",user).contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isForbidden());
  mvc.perform(get("/api/dashboard").header("Authorization",user)).andExpect(status().isOk()).andExpect(jsonPath("$.pacientes").doesNotExist());
  mvc.perform(post("/api/auth/logout").header("Authorization",user)).andExpect(status().isNoContent());
  mvc.perform(get("/api/formulas").header("Authorization",user)).andExpect(status().isUnauthorized());
  String medico=token("medico");
  mvc.perform(get("/api/pacientes").header("Authorization",medico)).andExpect(status().isOk());
  mvc.perform(post("/api/pacientes").header("Authorization",medico).contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isForbidden());
 }
 @Test void crudYTransaccionDeCitas()throws Exception{
  String admin=token("admin");
  mvc.perform(post("/api/pacientes").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isBadRequest());
  var paciente=Map.of("dni","90000001","nombres","Prueba","apellidos","Integración","fechaNacimiento","2000-01-01","telefono","999000001","correo","prueba@example.test");
  var p=mvc.perform(post("/api/pacientes").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(paciente))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long pid=json.readTree(p).get("id").asLong();
  mvc.perform(post("/api/pacientes").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(paciente))).andExpect(status().isConflict());
  String medicos=mvc.perform(get("/api/medicos").header("Authorization",admin)).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
  long mid=json.readTree(medicos).get(0).get("id").asLong();
  String fecha=LocalDate.now(ZoneId.of("America/Lima")).plusDays(5).atTime(10,0).toString();
  var cita=Map.of("pacienteId",pid,"medicoId",mid,"fechaHora",fecha,"motivo","Consulta de prueba");
  String c=mvc.perform(post("/api/citas").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(cita))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long cid=json.readTree(c).get("id").asLong();
  mvc.perform(post("/api/citas").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(cita))).andExpect(status().isConflict());
  mvc.perform(delete("/api/pacientes/"+pid).header("Authorization",admin)).andExpect(status().isConflict());
  mvc.perform(patch("/api/citas/"+cid+"/estado").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(Map.of("estado","CANCELADA")))).andExpect(status().isOk()).andExpect(jsonPath("$.estado").value("CANCELADA"));
  mvc.perform(delete("/api/citas/"+cid).header("Authorization",admin)).andExpect(status().isNoContent());
  mvc.perform(delete("/api/pacientes/"+pid).header("Authorization",admin)).andExpect(status().isNoContent());
 }
 @Test void corsYCrudFormula()throws Exception{
  mvc.perform(options("/api/formulas").header("Origin","http://localhost:4200").header("Access-Control-Request-Method","GET")).andExpect(status().isOk()).andExpect(header().string("Access-Control-Allow-Origin","http://localhost:4200"));
  String admin=token("admin");
  var formula=Map.of("nombre","Fórmula prueba","composicion","Ficticia","formaFarmaceutica","Gel","concentracion","N/A","indicaciones","Uso académico");
  String f=mvc.perform(post("/api/formulas").header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(formula))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long id=json.readTree(f).get("id").asLong();
  mvc.perform(put("/api/formulas/"+id).header("Authorization",admin).contentType(MediaType.APPLICATION_JSON).content(body(formula))).andExpect(status().isOk());
  mvc.perform(get("/api/formulas/"+id).header("Authorization",admin)).andExpect(status().isOk());
  mvc.perform(delete("/api/formulas/"+id).header("Authorization",admin)).andExpect(status().isNoContent());
 }
}

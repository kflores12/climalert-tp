package ar.edu.utn.frba.dds.services;


import ar.edu.utn.frba.dds.adapters.EmailAdapter;
import ar.edu.utn.frba.dds.models.entities.Email;
import ar.edu.utn.frba.dds.models.repositores.EmailRepositorio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
  private final EmailRepositorio emailRepositorio;
  private final EmailAdapter emailAdapter;
  private final String remitente;
  private final String[] destinatarios;

  public EmailService(
      EmailRepositorio emailRepositorio,
      EmailAdapter emailAdapter,
      @Value("${email.alertas.remitente}") String remitente,
      @Value("${email.alertas.destinatarios}") String destinatarios) {
    this.emailRepositorio = emailRepositorio;
    this.emailAdapter = emailAdapter;
    this.remitente = remitente;
    this.destinatarios = destinatarios.split(",");
  }

  public void enviarAlerta(String ciudad, double temperatura, int humedad) {
    String asunto = "Alerta climatica - " + ciudad;
    String contenido = armarContenido(ciudad, temperatura, humedad);

    for (String destinatario : destinatarios) {
      Email email = new Email(destinatario, remitente, asunto, contenido);
      email.enviar(emailAdapter);
      emailRepositorio.save(email);
    }
  }

  private String armarContenido(String ciudad, double temperatura, int humedad) {
    return "Se registraron condiciones climaticas fuera de lo normal en " + ciudad
        + ", con una temperatura de " + temperatura + "°C y una humedad del " + humedad
        + "%. Se recomienda tomar los recaudos necesarios.\n\n"
        + "Mensaje generado automaticamente por Climalert.";
  }

}


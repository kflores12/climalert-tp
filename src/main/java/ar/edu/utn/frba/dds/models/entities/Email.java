package ar.edu.utn.frba.dds.models.entities;

import ar.edu.utn.frba.dds.adapters.EmailAdapter;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class Email {
  private Long id;
  private String destinatario;
  private String remitente;
  private String asunto;
  private String contenido;
  private LocalDateTime fechaEnvio;
  private boolean enviado;

  public Email(String destinatario, String remitente, String asunto, String contenido) {
    this.destinatario = destinatario;
    this.remitente = remitente;
    this.asunto = asunto;
    this.contenido = contenido;
    this.enviado = false;
    this.fechaEnvio = LocalDateTime.now();
  }

  public void enviar(EmailAdapter adapter) {
    adapter.enviar(this);
    this.enviado = true;
  }
}

package ar.edu.utn.frba.dds.adapters;

import ar.edu.utn.frba.dds.models.entities.Email;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class JavaMailAdapter implements EmailAdapter {
  private final JavaMailSender mailSender;

  public JavaMailAdapter(JavaMailSender mailSender) {
    this.mailSender = mailSender;
  }

  @Override
  public void enviar(Email email) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom(email.getRemitente());
    message.setTo(email.getDestinatario());
    message.setSubject(email.getAsunto());
    message.setText(email.getContenido());

    mailSender.send(message);
  }
}

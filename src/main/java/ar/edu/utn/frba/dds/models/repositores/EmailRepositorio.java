package ar.edu.utn.frba.dds.models.repositores;

import ar.edu.utn.frba.dds.models.entities.Email;
import ar.edu.utn.frba.dds.models.entities.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmailRepositorio {

  List<Email> emails = new ArrayList<>();
  private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

  public Email save(Email email) {
    if (email.getId() == null) {
      email.setId(generadorId.siguiente());
      emails.add(email);
      return email;
    }
    delete(email);
    emails.add(email);
    return email;
  }

  public void delete(Email email) {
    if (email.getId() == null) {
      return;
    }
    emails.removeIf(c -> c.getId().equals(email.getId()));
  }

}

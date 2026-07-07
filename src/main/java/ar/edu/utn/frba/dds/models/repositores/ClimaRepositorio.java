package ar.edu.utn.frba.dds.models.repositores;


import ar.edu.utn.frba.dds.models.entities.Clima;
import ar.edu.utn.frba.dds.models.entities.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Repository
public class ClimaRepositorio {
  List<Clima> climas = new ArrayList<>();

  private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

  public Clima save(Clima clima) {
    if (clima.getId() == null) {
      clima.setId(generadorId.siguiente());
      climas.add(clima);
      return clima;
    }
    delete(clima);
    climas.add(clima);
    return clima;
  }

  public void delete(Clima clima) {
    if (clima.getId() == null) {
      return;
    }
    climas.removeIf(c -> c.getId().equals(clima.getId()));
  }

  public Optional<Clima> findLast() {
    return climas.stream()
        .max(Comparator.comparing(Clima::getFechaActualizacion));

  }
}

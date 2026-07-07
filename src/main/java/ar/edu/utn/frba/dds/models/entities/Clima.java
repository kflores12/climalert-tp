package ar.edu.utn.frba.dds.models.entities;


import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class Clima {
  private Long id;
  private String pais;
  private String ciudad;
  private Double temperatura;
  private Integer humedad;
  private LocalDateTime fechaActualizacion;

  public Clima() {
    this.fechaActualizacion = LocalDateTime.now();
  }

  public boolean esPeligroso() {
    return this.temperatura > 35 && this.humedad > 60;
  }

}

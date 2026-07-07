package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.Clima;
import ar.edu.utn.frba.dds.models.repositores.ClimaRepositorio;
import org.springframework.stereotype.Service;

@Service
public class AlertaService {
  private final ClimaRepositorio climaRepositorio;
  private final EmailService emailService;

  public AlertaService(ClimaRepositorio climaRepositorio, EmailService emailService) {
    this.climaRepositorio = climaRepositorio;
    this.emailService = emailService;
  }

  public void analizarClima() {
    Clima clima = climaRepositorio.findLast()
        .orElseThrow(() -> new RuntimeException("Error al obtener el clima"));
    if(clima.esPeligroso()){
      emailService.enviarAlerta(clima.getCiudad(), clima.getTemperatura(), clima.getHumedad());
    }

  }
}

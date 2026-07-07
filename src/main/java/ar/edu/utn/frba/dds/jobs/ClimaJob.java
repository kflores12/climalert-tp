package ar.edu.utn.frba.dds.jobs;

import ar.edu.utn.frba.dds.services.ClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaJob {
  private final ClimaService climaService;
  public ClimaJob(ClimaService climaService) {
    this.climaService = climaService;
  }

  @Scheduled(fixedRate = 300000)
  public void actualizarClima(){
    climaService.actualizarClima();
  }
}

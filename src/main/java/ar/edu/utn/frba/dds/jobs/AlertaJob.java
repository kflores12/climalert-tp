package ar.edu.utn.frba.dds.jobs;


import ar.edu.utn.frba.dds.services.AlertaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertaJob {
  private AlertaService alertaService;

  public AlertaJob(AlertaService alertaService) {
    this.alertaService = alertaService;
  }

  @Scheduled(fixedRate = 60000)
  public void enviarAlertas() {
    alertaService.analizarClima();
  }


}

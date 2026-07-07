package ar.edu.utn.frba.dds.services;


import ar.edu.utn.frba.dds.dto.ClimaDTO;
import ar.edu.utn.frba.dds.models.entities.Clima;
import ar.edu.utn.frba.dds.models.repositores.ClimaRepositorio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class ClimaService {

  private static final String CIUDAD = "CABA";

  private final ClimaRepositorio climaRepositorio;
  private final RestTemplate restTemplate;
  private final String apiKey;
  private final String baseUrl;

  public ClimaService(
      ClimaRepositorio climaRepositorio,
      RestTemplate restTemplate,
      @Value("${weather.api.key}") String apiKey,
      @Value("${weather.api.base-url}") String baseUrl) {
    this.climaRepositorio = climaRepositorio;
    this.restTemplate = restTemplate;
    this.apiKey = apiKey;
    this.baseUrl = baseUrl;
  }

  public void actualizarClima() {
      try {
        Clima clima = obtenerClimaDeAPI(CIUDAD);
        climaRepositorio.save(clima);
      } catch (Exception e) {
      }
  }

  private Clima obtenerClimaDeAPI(String ciudad) {
    String url = UriComponentsBuilder
        .fromHttpUrl(baseUrl + "/current.json")
        .queryParam("key", apiKey)
        .queryParam("q", ciudad)
        .queryParam("aqi", "no")
        .toUriString();

    ClimaDTO response = restTemplate.getForObject(url, ClimaDTO.class);

    Clima clima = new Clima();
    clima.setCiudad(ciudad);
    clima.setPais(response.location().pais());
    clima.setTemperatura(response.current().temperatura());
    clima.setHumedad(response.current().humedad());

    return clima;
  }


}

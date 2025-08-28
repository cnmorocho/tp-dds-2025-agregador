package ar.edu.utn.dds.k3003.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;

@Service
@Profile("!test")
public class FuenteClientImpl implements FuenteClient {
    private final RestTemplate restTemplate;
    @Value("${baseurl.fuente}") 
    private String baseUrl;


    public FuenteClientImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<HechoDTO> buscarHechosPorColeccion(String nombreColeccion) {
        return restTemplate.exchange(baseUrl + nombreColeccion + "/hechos", HttpMethod.GET, null,
                new ParameterizedTypeReference<List<HechoDTO>>() {
                }).getBody();
    }
}

package cl.rutina.webclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class SocioClient {

    private final WebClient webClient;

    public SocioClient(@Value("${socio-service.url}") String socioServidor){
        this.webClient = WebClient.builder().baseUrl(socioServidor).build();
    }

    public Map<String, Object> obtenerSocioId(Long id){

        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Socio no encontrado")))
                .bodyToMono(Map.class).block();

    }
}
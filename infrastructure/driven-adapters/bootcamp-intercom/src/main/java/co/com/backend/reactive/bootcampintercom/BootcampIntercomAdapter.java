package co.com.backend.reactive.bootcampintercom;

import co.com.backend.reactive.bootcampintercom.dtos.BootcampIntercomResponse;
import co.com.backend.reactive.model.bootcampdata.BootcampData;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataIntercom;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class BootcampIntercomAdapter implements BootcampDataIntercom {

    private final WebClient webClient;

    public BootcampIntercomAdapter(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://localhost:8082").build();
    }

    @Override
    public Mono<BootcampData> findById(Long id) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/api/v1/bootcamp/{id}")
                        .build(id))
                .retrieve()
                .bodyToMono(BootcampIntercomResponse.class)
                .filter(response -> response.getStatus() == 200 && response.getData() != null)
                .map(BootcampIntercomResponse::getData)
                .onErrorResume(e -> {
                    return Mono.empty();
                });
    }
}

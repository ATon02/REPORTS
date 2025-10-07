package co.com.backend.reactive.sqs.listener;

import co.com.backend.reactive.usecase.bootcampdata.BootcampDataUseCase;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.function.Function;

@Service
@Log4j2
@RequiredArgsConstructor
public class SQSProcessorRegisterBootcamp implements Function<Message, Mono<Void>> {

    private final BootcampDataUseCase bootcampDataUseCase;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> apply(Message message) {
        return Mono.fromCallable(() -> {
                    JsonNode body = objectMapper.readTree(message.body());
                    return body.get("bootcampId").asLong();
                })
                .flatMap(bootcampId -> {
                    log.info("Bootcamp ID recibido: {}",bootcampId);
                    return bootcampDataUseCase.saveDataBootcamp(bootcampId);
                })
                .onErrorResume(e -> {
                    log.error("Error procesando mensaje: {}",e.getMessage());
                    return Mono.empty();
                }).then();
    }
}

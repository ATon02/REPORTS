package co.com.backend.reactive.sqs.listener;

import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import co.com.backend.reactive.usecase.bootcampdata.BootcampDataUseCase;
import co.com.backend.reactive.usecase.registerinbootcamp.RegisterInBootcampUseCase;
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
public class SQSProcessorRegisterUserInBootcamp implements Function<Message, Mono<Void>> {

    private final RegisterInBootcampUseCase registerInBootcampUseCase;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> apply(Message message) {
        return Mono.fromCallable(() -> objectMapper.readValue(message.body(), UserRegisterInBootcamp.class))
                .flatMap(userRegister -> registerInBootcampUseCase.saveRegister(userRegister)
                        .then())
                .onErrorResume(e -> {
                    log.error("Error procesando mensaje: {}", e.getMessage(), e);
                    return Mono.empty();
                });
    }
}

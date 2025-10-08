package co.com.backend.reactive.api;

import co.com.backend.reactive.api.dtos.response.BaseResponse;
import co.com.backend.reactive.api.dtos.response.DTOResponseBootcampComplete;
import co.com.backend.reactive.api.mapper.BootcampResponseDTOMapper;
import co.com.backend.reactive.usecase.bootcampdata.BootcampDataUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class Handler {
    private final BootcampDataUseCase bootcampDataUseCase;
    private final BootcampResponseDTOMapper bootcampResponseDTOMapper;

    public Mono<ServerResponse> getMorePeopleRegistered(ServerRequest serverRequest) {
        return bootcampDataUseCase.getMorePeopleRegistered()
                .map(bootcampResponseDTOMapper::toResponseDTO)
                .flatMap(response -> {
                    BaseResponse<DTOResponseBootcampComplete> body = BaseResponse.<DTOResponseBootcampComplete>builder()
                            .status(200)
                            .message("Bootcamps retrieved successfully")
                            .path(serverRequest.path())
                            .timestamp(LocalDateTime.now())
                            .data(response)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

}

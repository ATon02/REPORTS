package co.com.backend.reactive.model.userregisterinbootcamp.gateways;

import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRegisterInBootcampRepository {
    Mono<UserRegisterInBootcamp> saveRegister(UserRegisterInBootcamp userRegisterInBootcamp);
    Flux<UserRegisterInBootcamp> findRegisterInBootcamp(Long bootcampId);
}

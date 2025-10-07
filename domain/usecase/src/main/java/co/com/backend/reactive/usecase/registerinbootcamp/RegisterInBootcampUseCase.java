package co.com.backend.reactive.usecase.registerinbootcamp;

import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import co.com.backend.reactive.model.userregisterinbootcamp.gateways.UserRegisterInBootcampRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterInBootcampUseCase {

    private final UserRegisterInBootcampRepository userRegisterInBootcampRepository;
    private final BootcampDataRepository bootcampDataRepository;

    public Mono<Void> saveRegister(UserRegisterInBootcamp registerInBootcamp){
        return userRegisterInBootcampRepository.saveRegister(registerInBootcamp)
                .flatMap(savedRegister ->
                        Flux.fromIterable(savedRegister.getBootcampIds())
                                .flatMap(bootcampDataRepository::updateRegistedPerson)
                                .then()
                );
    }
}

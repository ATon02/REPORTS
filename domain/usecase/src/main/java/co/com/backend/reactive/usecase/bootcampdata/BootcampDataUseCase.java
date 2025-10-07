package co.com.backend.reactive.usecase.bootcampdata;

import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataIntercom;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BootcampDataUseCase {

    private final BootcampDataRepository bootcampDataRepository;
    private final BootcampDataIntercom bootcampDataIntercom;

    public Mono<Void> saveDataBootcamp(Long bootcampId) {
        return bootcampDataIntercom.findById(bootcampId)
                .doOnNext(bootcampData -> bootcampData.setRegisteredPersons(0))
                .flatMap(bootcampDataRepository::saveBootcampData)
                .then();
    }
}

package co.com.backend.reactive.model.bootcampdata.gateways;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import reactor.core.publisher.Mono;

public interface BootcampDataRepository {
    Mono<Void> saveBootcampData(BootcampData bootcampData);
    Mono<Void> updateRegistedPerson(Long bootcampId);
    Mono<BootcampData> getMorePeopleRegistered();
}

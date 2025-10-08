package co.com.backend.reactive.usecase.bootcampdata;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataIntercom;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import co.com.backend.reactive.model.userregisterinbootcamp.gateways.UserRegisterInBootcampRepository;
import co.com.backend.reactive.usecase.bootcampdata.dtos.ResponseBootcampComplete;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BootcampDataUseCase {

    private final BootcampDataRepository bootcampDataRepository;
    private final BootcampDataIntercom bootcampDataIntercom;
    private final UserRegisterInBootcampRepository userRegisterInBootcampRepository;

    public Mono<Void> saveDataBootcamp(Long bootcampId) {
        return bootcampDataIntercom.findById(bootcampId)
                .doOnNext(bootcampData -> bootcampData.setRegisteredPersons(0))
                .flatMap(bootcampDataRepository::saveBootcampData)
                .then();
    }

    public Mono<ResponseBootcampComplete> getMorePeopleRegistered(){
        return bootcampDataRepository.getMorePeopleRegistered()
                .flatMap(bootcampData ->
                        userRegisterInBootcampRepository
                                .findRegisterInBootcamp(bootcampData.getId())
                                .collectList()
                                .map(users -> {
                                    ResponseBootcampComplete response = new ResponseBootcampComplete();
                                    response.setId(bootcampData.getId());
                                    response.setName(bootcampData.getName());
                                    response.setDescription(bootcampData.getDescription());
                                    response.setStartDate(bootcampData.getStartDate());
                                    response.setDurationInDays(bootcampData.getDurationInDays());
                                    response.setRegisteredPersons(bootcampData.getRegisteredPersons());
                                    response.setCapacities(bootcampData.getCapacities());
                                    response.setUsers(users);
                                    return response;
                                })
                );
    }
}

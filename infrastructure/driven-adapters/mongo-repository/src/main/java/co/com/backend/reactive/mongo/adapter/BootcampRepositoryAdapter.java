package co.com.backend.reactive.mongo.adapter;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import co.com.backend.reactive.mongo.entity.BootcampDocument;
import co.com.backend.reactive.mongo.helper.AdapterOperations;
import co.com.backend.reactive.mongo.repository.BootcampDBRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class BootcampRepositoryAdapter extends AdapterOperations<BootcampData/* change for domain model */, BootcampDocument/* change for adapter model */, String,
        BootcampDBRepository> implements BootcampDataRepository {

    public BootcampRepositoryAdapter(BootcampDBRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, BootcampData.class/* change for domain model */));
    }

    @Override
    public Mono<Void> saveBootcampData(BootcampData bootcampData) {
        return super.save(bootcampData).then();
    }

    @Override
    public Mono<Void> updateRegistedPerson(Long bootcampId) {
        return repository.findByBootcampId(bootcampId)
                .flatMap(bootcamp -> {
                    int current = bootcamp.getRegisteredPersons() != null ? bootcamp.getRegisteredPersons() : 0;
                    bootcamp.setRegisteredPersons(current + 1);
                    return repository.save(bootcamp);
                })
                .then();
    }

    @Override
    public Mono<BootcampData> getMorePeopleRegistered() {
        return repository.getMorePeopleRegistered().next().map(this::toEntity);
    }
}

package co.com.backend.reactive.mongo.adapter;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import co.com.backend.reactive.model.userregisterinbootcamp.gateways.UserRegisterInBootcampRepository;
import co.com.backend.reactive.mongo.entity.UserRegisterInBootcampDocument;
import co.com.backend.reactive.mongo.helper.AdapterOperations;
import co.com.backend.reactive.mongo.repository.BootcampDBRepository;
import co.com.backend.reactive.mongo.repository.RegisterInBootcampDBRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class RegisterInBootcampRepositoryAdapter extends AdapterOperations<UserRegisterInBootcamp/* change for domain model */, UserRegisterInBootcampDocument/* change for adapter model */, String,
        RegisterInBootcampDBRepository> implements UserRegisterInBootcampRepository {

    public RegisterInBootcampRepositoryAdapter(RegisterInBootcampDBRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, UserRegisterInBootcamp.class/* change for domain model */));
    }

    @Override
    public Mono<UserRegisterInBootcamp> saveRegister(UserRegisterInBootcamp userRegisterInBootcamp) {
        return super.save(userRegisterInBootcamp);
    }

    @Override
    public Flux<UserRegisterInBootcamp> findRegisterInBootcamp(Long bootcampId) {
        return repository.findRegisterInBootcamp(bootcampId).map(this::toEntity);
    }
}

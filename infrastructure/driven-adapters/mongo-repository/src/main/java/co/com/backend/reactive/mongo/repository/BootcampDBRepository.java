package co.com.backend.reactive.mongo.repository;

import co.com.backend.reactive.mongo.entity.BootcampDocument;
import co.com.backend.reactive.mongo.helper.ConstRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BootcampDBRepository extends ReactiveMongoRepository<BootcampDocument/* change for adapter model */, String>, ReactiveQueryByExampleExecutor<BootcampDocument/* change for adapter model */> {
    @Query(ConstRepository.FIND_BY_BOOTCAMP_ID)
    Mono<BootcampDocument> findByBootcampId(Long bootcampId);
    @Query(value = ConstRepository.GET_MORE_PEOPLE_REGISTERED, sort = ConstRepository.GET_MORE_PEOPLE_REGISTERED_SORT)
    Flux<BootcampDocument> getMorePeopleRegistered();
}

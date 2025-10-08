package co.com.backend.reactive.mongo.repository;

import co.com.backend.reactive.mongo.entity.UserRegisterInBootcampDocument;
import co.com.backend.reactive.mongo.helper.ConstRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import reactor.core.publisher.Flux;

public interface RegisterInBootcampDBRepository extends ReactiveMongoRepository<UserRegisterInBootcampDocument/* change for adapter model */, String>, ReactiveQueryByExampleExecutor<UserRegisterInBootcampDocument/* change for adapter model */> {
    @Query(value = ConstRepository.FIND_REGISTER_IN_BOOTCAMP, fields = ConstRepository.FIND_REGISTER_IN_BOOTCAMP_FIELDS)
    Flux<UserRegisterInBootcampDocument> findRegisterInBootcamp(Long bootcampId);
}

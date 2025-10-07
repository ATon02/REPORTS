package co.com.backend.reactive.mongo.repository;

import co.com.backend.reactive.mongo.entity.UserRegisterInBootcampDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;

public interface RegisterInBootcampDBRepository extends ReactiveMongoRepository<UserRegisterInBootcampDocument/* change for adapter model */, String>, ReactiveQueryByExampleExecutor<UserRegisterInBootcampDocument/* change for adapter model */> {
}

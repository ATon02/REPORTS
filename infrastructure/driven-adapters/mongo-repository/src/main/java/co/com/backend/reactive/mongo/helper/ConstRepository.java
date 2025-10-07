package co.com.backend.reactive.mongo.helper;

public final class ConstRepository {
    private ConstRepository() {}
    public static final String FIND_BY_BOOTCAMP_ID = "{ 'bootcampId': ?0 }";
}

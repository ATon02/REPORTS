package co.com.backend.reactive.mongo.helper;

public final class ConstRepository {
    private ConstRepository() {}
    public static final String FIND_BY_BOOTCAMP_ID = "{ 'bootcampId': ?0 }";
    public static final String GET_MORE_PEOPLE_REGISTERED = "{ }";
    public static final String GET_MORE_PEOPLE_REGISTERED_SORT = "{ 'registeredPersons': -1 }";
    public static final String FIND_REGISTER_IN_BOOTCAMP = "{ 'bootcampIds' : ?0 }";
    public static final String FIND_REGISTER_IN_BOOTCAMP_FIELDS = "{ 'password' : 0 }";
}

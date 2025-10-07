package co.com.backend.reactive.mongo.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "register-user-bootcamp")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UserRegisterInBootcampDocument {
    private Long userId;
    private String name;
    private String email;
    private List<Long> bootcampIds;
}

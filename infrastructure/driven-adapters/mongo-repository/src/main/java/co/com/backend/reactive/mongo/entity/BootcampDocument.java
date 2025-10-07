package co.com.backend.reactive.mongo.entity;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "bootcamps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BootcampDocument {
    @Id
    private String documentId;
    @Field(name = "bootcampId")
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private Integer durationInDays;
    private Integer registeredPersons;
    private List<CapacityDataDocument> capacities;
}

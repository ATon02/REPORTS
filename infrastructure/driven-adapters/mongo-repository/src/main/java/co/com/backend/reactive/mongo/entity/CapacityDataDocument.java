package co.com.backend.reactive.mongo.entity;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CapacityDataDocument {
    private Long id;
    private String name;
    private String description;
    private List<TecnologyDataDocument> tecnologies;
}

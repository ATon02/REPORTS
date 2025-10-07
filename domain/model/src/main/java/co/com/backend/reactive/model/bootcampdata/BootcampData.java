package co.com.backend.reactive.model.bootcampdata;
import co.com.backend.reactive.model.bootcampdata.models.CapacityData;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BootcampData {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private Integer durationInDays;
    private Integer registeredPersons;
    private List<CapacityData> capacities;
}

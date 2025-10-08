package co.com.backend.reactive.api.dtos.response;

import co.com.backend.reactive.model.bootcampdata.models.CapacityData;
import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class DTOResponseBootcampComplete {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private Integer durationInDays;
    private Integer registeredPersons;
    private List<CapacityData> capacities;
    private List<DTOResponseUserRegisterInBootcamp> users;
}

package co.com.backend.reactive.usecase.bootcampdata.dtos;

import co.com.backend.reactive.model.bootcampdata.models.CapacityData;

import java.time.LocalDate;
import java.util.List;

import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ResponseBootcampComplete {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private Integer durationInDays;
    private Integer registeredPersons;
    private List<CapacityData> capacities;
    private List<UserRegisterInBootcamp> users;
}

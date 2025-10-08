package co.com.backend.reactive.api.dtos.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class DTOResponseUserRegisterInBootcamp {
    private String name;
    private String email;
}

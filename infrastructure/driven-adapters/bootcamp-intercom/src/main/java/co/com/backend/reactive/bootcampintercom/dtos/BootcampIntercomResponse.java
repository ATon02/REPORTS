package co.com.backend.reactive.bootcampintercom.dtos;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BootcampIntercomResponse {
    private int status;
    private String message;
    private String path;
    private String timestamp;
    private BootcampData data;
}
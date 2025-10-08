package co.com.backend.reactive.api.mapper;


import co.com.backend.reactive.api.dtos.response.DTOResponseBootcampComplete;
import co.com.backend.reactive.usecase.bootcampdata.dtos.ResponseBootcampComplete;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BootcampResponseDTOMapper {

    DTOResponseBootcampComplete toResponseDTO(ResponseBootcampComplete responseBootcampComplete);
}
package co.com.backend.reactive.usecase.bootcampdata;

import co.com.backend.reactive.model.bootcampdata.BootcampData;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataIntercom;
import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BootcampDataUseCaseTest {

    @Mock
    private BootcampDataRepository bootcampDataRepository;

    @Mock
    private BootcampDataIntercom bootcampDataIntercom;

    @InjectMocks
    private BootcampDataUseCase bootcampDataUseCase;

    private BootcampData bootcampData;

    @BeforeEach
    void setUp() {
        bootcampData = new BootcampData();
        bootcampData.setId(1L);
        bootcampData.setRegisteredPersons(5);
    }

    @Test
    void saveDataBootcamp_ShouldResetRegisteredPersonsAndSave_WhenBootcampExists() {
        when(bootcampDataIntercom.findById(1L)).thenReturn(Mono.just(bootcampData));
        when(bootcampDataRepository.saveBootcampData(any(BootcampData.class))).thenReturn(Mono.empty());

        StepVerifier.create(bootcampDataUseCase.saveDataBootcamp(1L))
                .verifyComplete();

        verify(bootcampDataIntercom, times(1)).findById(1L);
        verify(bootcampDataRepository, times(1)).saveBootcampData(bootcampData);

        assertEquals(0, bootcampData.getRegisteredPersons(), "registeredPersons should be reset to 0");
        assertEquals(1L, bootcampData.getId(), "Bootcamp ID should remain unchanged");
    }

    @Test
    void saveDataBootcamp_ShouldCompleteWithoutSaving_WhenBootcampDoesNotExist() {
        when(bootcampDataIntercom.findById(2L)).thenReturn(Mono.empty());

        StepVerifier.create(bootcampDataUseCase.saveDataBootcamp(2L))
                .verifyComplete();

        verify(bootcampDataIntercom, times(1)).findById(2L);
        verify(bootcampDataRepository, never()).saveBootcampData(any());
    }


}
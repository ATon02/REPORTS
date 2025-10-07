package co.com.backend.reactive.usecase.registerinbootcamp;

import co.com.backend.reactive.model.bootcampdata.gateways.BootcampDataRepository;
import co.com.backend.reactive.model.userregisterinbootcamp.UserRegisterInBootcamp;
import co.com.backend.reactive.model.userregisterinbootcamp.gateways.UserRegisterInBootcampRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterInBootcampUseCaseTest {

    @Mock
    private UserRegisterInBootcampRepository userRegisterInBootcampRepository;

    @Mock
    private BootcampDataRepository bootcampDataRepository;

    @InjectMocks
    private RegisterInBootcampUseCase registerInBootcampUseCase;

    private UserRegisterInBootcamp register;

    @BeforeEach
    void setUp() {
        register = new UserRegisterInBootcamp();
        register.setUserId(1L);
        register.setName("Anderson");
        register.setEmail("anderson@gmail.com");
        register.setBootcampIds(Arrays.asList(9L, 10L));
    }

    @Test
    void saveRegister_ShouldSaveUserAndUpdateAllBootcamps() {
        when(userRegisterInBootcampRepository.saveRegister(register))
                .thenReturn(Mono.just(register));

        when(bootcampDataRepository.updateRegistedPerson(9L)).thenReturn(Mono.empty());
        when(bootcampDataRepository.updateRegistedPerson(10L)).thenReturn(Mono.empty());

        StepVerifier.create(registerInBootcampUseCase.saveRegister(register))
                .verifyComplete();

        verify(userRegisterInBootcampRepository, times(1)).saveRegister(register);
        verify(bootcampDataRepository, times(1)).updateRegistedPerson(9L);
        verify(bootcampDataRepository, times(1)).updateRegistedPerson(10L);
    }

    @Test
    void saveRegister_ShouldHandleEmptyBootcampIds() {
        register.setBootcampIds(Arrays.asList());

        when(userRegisterInBootcampRepository.saveRegister(register))
                .thenReturn(Mono.just(register));

        StepVerifier.create(registerInBootcampUseCase.saveRegister(register))
                .verifyComplete();

        verify(userRegisterInBootcampRepository, times(1)).saveRegister(register);
        verify(bootcampDataRepository, never()).updateRegistedPerson(anyLong());
    }


}

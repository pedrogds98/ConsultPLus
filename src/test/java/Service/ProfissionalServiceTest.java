package Service;

import br.com.consulplus.consulplus.dto.ProfissionalDto;
import br.com.consulplus.consulplus.model.Profissional;
import br.com.consulplus.consulplus.repository.ProfissionalRepository;
import br.com.consulplus.consulplus.service.ProfissionalService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProfissionalServiceTest {
    @Mock
    private ProfissionalRepository profissionalRepository;

    @InjectMocks
    private ProfissionalService profissionalService;

    @Test
    void DeveDevolverUmProfissionalQuandoCpfExiste() {
        Profissional profissional = new Profissional(1L, "Paulo", "Médico", "12345678998",
                new ArrayList<>());

        when(profissionalRepository.findByCpf("12345678998"))
                .thenReturn(Optional.of(profissional));

        Optional<ProfissionalDto> profissionalEncontrado = profissionalService.buscarProfissionalPorCpf("12345678998");

        assertNotNull(profissionalEncontrado);
        assertEquals("12345678998", profissionalEncontrado.get().getCpf());
    }
}

package Service;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.repository.PacienteRepository;
import br.com.consulplus.consulplus.service.PacienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {
    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void DeveDevolverUmPacienteQuandoCpfExiste() {
        Paciente paciente = new Paciente(1L, "joão", "14/09/1998","1234567899", true );


        when(pacienteRepository.findByCpf("1234567899"))
                .thenReturn(Optional.of(paciente));

        Optional<PacienteDto> pacienteEncontrado = pacienteService.buscarPacientePorCpf("1234567899");

        assertTrue(pacienteEncontrado.isPresent());
        assertEquals("1234567899", pacienteEncontrado.get().getCpf());
    }
}

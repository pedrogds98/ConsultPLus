package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PacienteService {

    private PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Optional<Paciente> cadastrarPaciente(Paciente paciente, String cpf) {;
        Boolean pacienteCadastrado = pacienteRepository.existsByCpf(cpf);
        if (pacienteCadastrado == true){
            return Optional.empty();
        }
        Paciente pacienteSalvo = pacienteRepository.save(paciente);
        return Optional.of(pacienteSalvo);
    }
}

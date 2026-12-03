package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Optional<PacienteDto> cadastrarPaciente(PacienteDto pacienteNovo, String cpf) {
        Boolean pacienteCadastrado = pacienteRepository.existsByCpf(cpf);
        if (pacienteCadastrado == true) {
            return Optional.empty();
        }
        Paciente pacienteSave = toEntity(pacienteNovo);
        pacienteRepository.save(pacienteSave);
        return Optional.of(toDto(pacienteSave));
    }

    public PacienteDto toDto(Paciente paciente) {
        return new PacienteDto(paciente.getId(), paciente.getNome(), paciente.getDataNascimento(), paciente.getCpf());
    }

    public static Paciente toEntity(PacienteDto pacienteDto) {
        return new Paciente(pacienteDto.getId(), pacienteDto.getNome(), pacienteDto.getDataNascimento(),
                pacienteDto.getCpf());
    }

    public Optional<List<PacienteDto>> listarPacientes() {
        List<PacienteDto> listaDePacientes = pacienteRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
        if (listaDePacientes.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(listaDePacientes);
    }
}

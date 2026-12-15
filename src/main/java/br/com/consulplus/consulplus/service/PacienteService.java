package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.exception.PacienteJaCadastrado;
import br.com.consulplus.consulplus.exception.PacienteNaoEncontrado;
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
        if (pacienteCadastrado) {
            throw new PacienteJaCadastrado("Paciente já está cadastrado no sistema");
        }
        Paciente pacienteSave = toEntity(pacienteNovo);
        pacienteRepository.save(pacienteSave);
        return Optional.of(toDto(pacienteSave));
    }

    public Optional<PacienteDto> atualizarPaciente(Long id, PacienteDto pacienteDto) {
        Optional<Paciente> pacienteEncontrado = pacienteRepository.findById(id);
        if (pacienteEncontrado.isEmpty()) {
            return Optional.empty();
        }
        Paciente paciente = pacienteEncontrado.get();
        paciente.setNome(pacienteDto.getNome());
        paciente.setDataNascimento(pacienteDto.getDataNascimento());
        paciente.setCpf(pacienteDto.getCpf());
        pacienteRepository.save(paciente);
        return Optional.of(paciente).map(this::toDto);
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

    public PacienteDto buscarPacientePorCpf(String cpf) {
        PacienteDto buscarPaciente = pacienteRepository.findByCpf(cpf)
                .map(this::toDto)
                .orElseThrow(() -> new PacienteNaoEncontrado("Paciente não encontrado"));
        return buscarPaciente;
    }

    public Optional<PacienteDto> inativarPaciente(String cpf) {
        Optional<Paciente> pacienteInativado = pacienteRepository.findByCpf(cpf);
        if (pacienteInativado.isEmpty()) {
            return Optional.empty();
        }
        Paciente paciente = pacienteInativado.get();
        paciente.setStatus(false);

        pacienteRepository.save(paciente);
        return Optional.of(toDto(paciente));
    }

    public PacienteDto toDto(Paciente paciente) {
        return new PacienteDto(paciente.getId(), paciente.getNome(), paciente.getDataNascimento(), paciente.getCpf(),
                paciente.isStatus());
    }

    public static Paciente toEntity(PacienteDto pacienteDto) {
        return new Paciente(pacienteDto.getId(), pacienteDto.getNome(), pacienteDto.getDataNascimento(),
                pacienteDto.getCpf(), pacienteDto.isStatus());
    }
}

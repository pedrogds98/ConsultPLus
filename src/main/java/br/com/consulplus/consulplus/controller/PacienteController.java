package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.service.PacienteService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Getter
@Setter
@RequestMapping("/pacientes")
public class PacienteController {

    private PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<PacienteDto> cadastrarPaciente(@RequestBody PacienteDto paciente) {
        Optional<PacienteDto> pacienteCadastrado = pacienteService.cadastrarPaciente(paciente, paciente.getCpf());
        if (pacienteCadastrado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(paciente);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<PacienteDto>> listarPacientes() {
        Optional<List<PacienteDto>> listaDePacientes = pacienteService.listarPacientes();
        if (listaDePacientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(listaDePacientes.get());
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<PacienteDto> buscarPacientePorCpf(@PathVariable String cpf) {
        Optional<PacienteDto> buscarPaciente = pacienteService.buscarPacientePorCpf(cpf);
        if (buscarPaciente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(buscarPaciente.get());
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<PacienteDto> atualizarCadastro(@PathVariable Long id, @RequestBody PacienteDto pacienteDto) {
        Optional<PacienteDto> atualizarPaciente = pacienteService.atualizarPaciente(id, pacienteDto);
        if (atualizarPaciente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(atualizarPaciente.get());
    }

    @PutMapping("/{cpf}/inativar")
    public ResponseEntity<PacienteDto> inativarPaciente(@PathVariable String cpf) {
        Optional<PacienteDto> pacienteInativado = pacienteService.inativarPaciente(cpf);
        if (pacienteInativado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

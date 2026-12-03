package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.service.PacienteService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@Getter
@Setter
public class PacienteController {

    private PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping("/paciente")
    public ResponseEntity<PacienteDto> cadastrarPaciente(@RequestBody PacienteDto paciente) {
        Optional<PacienteDto> pacienteCadastrado = pacienteService.cadastrarPaciente(paciente, paciente.getCpf());
        if (pacienteCadastrado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(paciente);
    }

    @GetMapping("/pacientes")
    public ResponseEntity<List<PacienteDto>> listarPacientes() {
        Optional<List<PacienteDto>> listaDePacientes = pacienteService.listarPacientes();
        if (listaDePacientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(listaDePacientes.get());

    }
}


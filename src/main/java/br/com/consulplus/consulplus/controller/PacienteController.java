package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.service.PacienteService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<Paciente> cadastrarPaciente(@RequestBody Paciente paciente){
        Optional<Paciente> pacienteCadastrado = pacienteService.cadastrarPaciente(paciente, paciente.getCpf());
        if (pacienteCadastrado.isEmpty()){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(paciente);
    }
}

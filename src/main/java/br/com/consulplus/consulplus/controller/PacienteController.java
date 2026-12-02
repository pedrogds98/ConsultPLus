package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.service.PacienteService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Getter
@Setter
public class PacienteController {

    private PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }
}

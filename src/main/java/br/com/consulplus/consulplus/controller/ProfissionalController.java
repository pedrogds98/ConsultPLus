package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.service.ProfissionalService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfissionalController {

    private ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }
}

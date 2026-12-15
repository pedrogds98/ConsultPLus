package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.dto.ProfissionalDto;
import br.com.consulplus.consulplus.service.ProfissionalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profissional")
public class ProfissionalController {

    private ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @GetMapping
    public ResponseEntity<List<ProfissionalDto>> listarProfissionais() {
        List<ProfissionalDto> listaDeProfissionais = profissionalService.listarProfissionais();
        if (listaDeProfissionais.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(listaDeProfissionais);
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<ProfissionalDto> buscarProfissionalPorCpf(@PathVariable String cpf) {
        Optional<ProfissionalDto> profissionalBuscado = profissionalService.buscarProfissionalPorCpf(cpf);
        if (profissionalBuscado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(profissionalBuscado.get());
    }

    @PostMapping
    public ResponseEntity<ProfissionalDto> cadastroProfissional(@RequestBody ProfissionalDto profissionalDto, String cpf) {
        Optional<ProfissionalDto> profissionalSalvo = profissionalService.cadastroProfissional(profissionalDto, cpf);
        if (profissionalSalvo.isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(profissionalSalvo.get());
    }

}

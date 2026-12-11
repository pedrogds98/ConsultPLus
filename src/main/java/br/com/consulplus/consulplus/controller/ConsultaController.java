package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.dto.ConsultaDto;
import br.com.consulplus.consulplus.model.Consulta;
import br.com.consulplus.consulplus.service.ConsultaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class ConsultaController {

    private ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @GetMapping("/consultas")
    ResponseEntity<List<Consulta>> listarTodas() {
        List<Consulta> listaDeConsulta = consultaService.listarTodas();
        if (listaDeConsulta.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(listaDeConsulta);
    }

    @PostMapping("/consultas")
    public ResponseEntity<ConsultaDto> criarConsulta(@RequestBody ConsultaDto consultaDto){
        Optional<ConsultaDto> consultaCriada = consultaService.criarConsulta(consultaDto);
        if (consultaCriada.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaCriada.get());
    }
}
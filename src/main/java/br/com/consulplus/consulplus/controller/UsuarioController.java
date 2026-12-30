package br.com.consulplus.consulplus.controller;

import br.com.consulplus.consulplus.dto.CadastroUsuarioDto;
import br.com.consulplus.consulplus.dto.UsuarioDto;
import br.com.consulplus.consulplus.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UsuarioController {

    private UsuarioService usuarioService;


    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastrarUsuario")
    public ResponseEntity<UsuarioDto> cadastrarUsuario(@RequestBody CadastroUsuarioDto usuarioBody){
        Optional<UsuarioDto> usuarioCadastro = usuarioService.cadastrarUsuario(usuarioBody);
        if (usuarioCadastro.isEmpty()){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCadastro.get());
    }
}

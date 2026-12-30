package br.com.consulplus.consulplus.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class CadastroUsuarioDto {
    private Long id;

    private String nome;
    private String usuario;
    private String senha;
    private String cpf;
    private String email;

}

package br.com.consulplus.consulplus.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PacienteDto {

    private Long id;
    private String nome;
    private String dataNascimento;
    private String cpf;
    private boolean status;
}

package br.com.consulplus.consulplus.dto;

import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.model.Profissional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaDto {
    private Long id;
    private String nome;
    private String cpf;
    private LocalDateTime dateHora;
    private String status;
    private Paciente paciente;
    private Profissional profissional;
}

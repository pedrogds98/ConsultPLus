package br.com.consulplus.consulplus.dto;

import br.com.consulplus.consulplus.model.Paciente;
import br.com.consulplus.consulplus.model.Profissional;
import jakarta.persistence.ManyToOne;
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
    private LocalDateTime dateHora;
    private String status;
    @ManyToOne
    private Paciente paciente;

    @ManyToOne
    private Profissional profissional;
}

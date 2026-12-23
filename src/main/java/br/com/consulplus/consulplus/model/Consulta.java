package br.com.consulplus.consulplus.model;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.dto.ProfissionalDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private LocalDateTime dateHora;
    private String status;
    @ManyToOne
    private Paciente paciente;

    @ManyToOne
    private Profissional profissional;
}

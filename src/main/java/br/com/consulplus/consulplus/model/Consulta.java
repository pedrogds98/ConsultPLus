package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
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

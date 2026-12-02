package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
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

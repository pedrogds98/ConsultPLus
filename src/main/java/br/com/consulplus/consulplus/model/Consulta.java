package br.com.consulplus.consulplus.model;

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

    private String nome;
    private String cpf;
    private LocalDateTime dateHora;
    private String status;
    @ManyToOne
    private Paciente paciente;

    @ManyToOne
    private Profissional profissional;
}

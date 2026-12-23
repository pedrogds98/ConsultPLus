package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String dataNascimento;
    private String cpf;
    private boolean status;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Consulta> consultas;

    public Paciente(Long id, String nome, String dataNascimento, String cpf, boolean status) {
    }
}

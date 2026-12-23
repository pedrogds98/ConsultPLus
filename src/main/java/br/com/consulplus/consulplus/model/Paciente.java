package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.repository.cdi.Eager;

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

    @OneToMany(fetch = FetchType.LAZY)
    private List<Consulta> consultas2;

    public Paciente(Long id, String nome, String dataNascimento, String cpf, boolean status) {
    }
}

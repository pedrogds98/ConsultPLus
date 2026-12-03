package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Profissional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String profissao;

    @OneToMany(mappedBy = "profissional")
    private List<Consulta> consultas = new ArrayList<>();
}

package br.com.consulplus.consulplus.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Profissional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String profissao;

    @OneToMany(mappedBy = "profissional_id")
    private List<Consulta> consultas = new ArrayList<>();

}

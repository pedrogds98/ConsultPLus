package br.com.consulplus.consulplus.dto;

import br.com.consulplus.consulplus.model.Consulta;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProfissionalDto {

    private Long id;
    private String nome;
    private String profissao;
    private String cpf;

    @OneToMany(mappedBy = "profissional")
    private List<Consulta> consultas = new ArrayList<>();
}

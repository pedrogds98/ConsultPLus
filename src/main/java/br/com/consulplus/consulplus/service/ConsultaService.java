package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.model.Consulta;
import br.com.consulplus.consulplus.repository.ConsultaRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class ConsultaService {

    private ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public List<Consulta> listarTodas() {
        List<Consulta> listaDeConsulta = consultaRepository.findAll()
                .stream()
                .toList();
        return listaDeConsulta;
    }
}


package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    private PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }
}

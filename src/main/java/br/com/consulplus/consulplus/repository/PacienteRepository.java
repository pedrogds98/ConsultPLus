package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Boolean existsByCpf(String cpf);
}

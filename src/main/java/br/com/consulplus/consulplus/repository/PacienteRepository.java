package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}

package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Boolean existsByCpf(String cpf);
}

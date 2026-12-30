package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    Optional<Consulta> findByCpf(String cpf);

}

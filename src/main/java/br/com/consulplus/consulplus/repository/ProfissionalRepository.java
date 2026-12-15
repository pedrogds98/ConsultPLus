package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.dto.ProfissionalDto;
import br.com.consulplus.consulplus.model.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    Boolean existsByCpf(ProfissionalDto profissionalDto, String cpf);

    Optional<Profissional> findByCpf(String cpf);
}

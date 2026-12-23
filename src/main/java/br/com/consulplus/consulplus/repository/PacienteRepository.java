package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.dto.PacienteDto;
import br.com.consulplus.consulplus.model.Paciente;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Boolean existsByCpf(String cpf);

    Optional<Paciente> findByCpf(String cpf);


    @EntityGraph(attributePaths = {"consultas2"})
    @Query("select p from Paciente p where p.id = :id")
    Optional<Paciente> buscarPaciente(@Param("id") Long id);
}

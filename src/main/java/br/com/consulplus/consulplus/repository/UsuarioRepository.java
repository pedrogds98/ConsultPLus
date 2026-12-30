package br.com.consulplus.consulplus.repository;

import br.com.consulplus.consulplus.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Boolean findByCpf(String usuarioDto);

    Boolean existsByCpf(String cpf);
}

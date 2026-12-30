package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.dto.CadastroUsuarioDto;
import br.com.consulplus.consulplus.dto.UsuarioDto;
import br.com.consulplus.consulplus.model.Usuario;
import br.com.consulplus.consulplus.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder enconder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Optional<UsuarioDto> cadastrarUsuario(CadastroUsuarioDto usuarioBody) {
        boolean usuarioCadastro = usuarioRepository.existsByCpf(usuarioBody.getCpf());
        if (usuarioCadastro == true) {
            return Optional.empty();
        }
        String senhaCript = enconder.encode(usuarioBody.getSenha());
        usuarioBody.setSenha(senhaCript);
        Usuario usuarioNovo = new Usuario(usuarioBody.getId(), usuarioBody.getNome(), usuarioBody.getCpf());
        usuarioRepository.save(usuarioNovo);
        return Optional.of(toDto(usuarioNovo));
    }

    private UsuarioDto toDto(Usuario entity) {
        return new UsuarioDto(entity.getId(), entity.getCpf(), null);
    }
}
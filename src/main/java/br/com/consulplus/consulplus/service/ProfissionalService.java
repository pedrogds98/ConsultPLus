package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.dto.ProfissionalDto;
import br.com.consulplus.consulplus.model.Profissional;
import br.com.consulplus.consulplus.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfissionalService {

    private ProfissionalRepository profissionalRepository;

    public ProfissionalService(ProfissionalRepository profissionalRepository) {
        this.profissionalRepository = profissionalRepository;
    }

    public List<ProfissionalDto> listarProfissionais() {
        List<ProfissionalDto> listaDeProfissionais = profissionalRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
        return listaDeProfissionais;
    }

    public Optional<ProfissionalDto> cadastroProfissional(ProfissionalDto profissionalDto, String cpf) {
        Boolean profissionalCadastrado = profissionalRepository.existsByCpf(profissionalDto, cpf);
        if (profissionalCadastrado == true) {
            return Optional.empty();
        }
        Profissional profissionalSalvo = toEntity(profissionalDto);
        profissionalRepository.save(profissionalSalvo);
        return Optional.of(toDto(profissionalSalvo));
    }

    public Optional<ProfissionalDto> buscarProfissionalPorCpf(String cpf) {
        Optional<Profissional> profissionalEncontrado = profissionalRepository.findByCpf(cpf);
        if (profissionalEncontrado.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(toDto(profissionalEncontrado.get()));
    }

    public ProfissionalDto toDto(Profissional profissional) {
        return new ProfissionalDto(profissional.getId(), profissional.getNome(), profissional.getProfissao(),
                profissional.getCpf(), profissional.getConsultas());
    }

    public static Profissional toEntity(ProfissionalDto profissionalDto) {
        return new Profissional(profissionalDto.getId(), profissionalDto.getNome(), profissionalDto.getProfissao(),
                profissionalDto.getCpf(), profissionalDto.getConsultas());
    }
}

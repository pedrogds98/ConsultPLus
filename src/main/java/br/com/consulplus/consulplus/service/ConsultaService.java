package br.com.consulplus.consulplus.service;

import br.com.consulplus.consulplus.dto.ConsultaDto;
import br.com.consulplus.consulplus.model.Consulta;
import br.com.consulplus.consulplus.repository.ConsultaRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Getter
@Setter
public class ConsultaService {

    private ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public List<Consulta> listarTodas() {
        List<Consulta> listaDeConsulta = consultaRepository.findAll()
                .stream()
                .toList();
        return listaDeConsulta;
    }

    public Optional<ConsultaDto> criarConsulta(ConsultaDto consultaDto) {
        Consulta consultaSalva = consultaRepository.save(toEntity(consultaDto));
        return Optional.of(toDto(consultaSalva));
    }

    public Optional<ConsultaDto> atualizarConsulta(String cpf, ConsultaDto consulta) {
        Optional<ConsultaDto> atualizarConsulta = consultaRepository.findByCpf(cpf, consulta);
        if (atualizarConsulta.isEmpty()){
            return Optional.empty();
        }
        ConsultaDto consultaNova = atualizarConsulta.get();
        consultaNova.setDateHora(consulta.getDateHora());
        consultaNova.setStatus(consulta.getStatus());
        consultaNova.setPaciente(consulta.getPaciente());
        consultaNova.setProfissional(consulta.getProfissional());
        consultaRepository.save(toEntity(consultaNova));
        return Optional.of(consultaNova);
    }

    public ConsultaDto toDto(Consulta consulta) {
        return new ConsultaDto(consulta.getId(), consulta.getDateHora(), consulta.getStatus(), consulta.getPaciente(),
                consulta.getProfissional());
    }

    public Consulta toEntity(ConsultaDto consultaDto) {
        return new Consulta(consultaDto.getId(), consultaDto.getDateHora(), consultaDto.getStatus(),
                consultaDto.getPaciente(), consultaDto.getProfissional());
    }
}

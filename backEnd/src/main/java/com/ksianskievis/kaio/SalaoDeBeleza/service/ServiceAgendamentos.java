package com.ksianskievis.kaio.SalaoDeBeleza.service;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoRequestAgendamento;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoResponseAgendamento;
import com.ksianskievis.kaio.SalaoDeBeleza.exception.RegraDeNegocioException;
import com.ksianskievis.kaio.SalaoDeBeleza.model.CargosUsuarios;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelAgendamentos;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelServico;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;
import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryAgendamentos;
import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryServico;
import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceAgendamentos {

    private final RepositoryAgendamentos repositoryAgendamentos;
    private final RepositoryUser repositoryUser;
    private final JwtService jwtService;
    private final RepositoryServico repositoryServico;

    public List<DtoResponseAgendamento> listarMeusAgendamentos(ModelUser usuarioLogado, LocalDate dataInicio, LocalDate dataFim) {

        LocalDateTime inicio = (dataInicio != null) ? dataInicio.atStartOfDay() : null;
        LocalDateTime fim = (dataFim != null) ? dataFim.atTime(LocalTime.MAX) : null;

        List<ModelAgendamentos> agendamentos = switch (usuarioLogado.getCargos()) {
            case CLIENTE -> repositoryAgendamentos.buscarPorClienteEPeriodo(usuarioLogado.getId(), inicio, fim);
            case CABELEIREIRA -> repositoryAgendamentos.buscarPorCabeleireiraEPeriodo(usuarioLogado.getId(), inicio, fim);
            default -> throw new RegraDeNegocioException("Perfil sem permissão para listar agendamentos.");
        };

        return agendamentos.stream()
                .map(DtoResponseAgendamento::new)
                .toList();
    }

    public DtoResponseAgendamento criarAgendamento(DtoRequestAgendamento dtoRequestAgendamento,ModelUser usuarioLogado) {
        ModelUser cabeleireira = repositoryUser.findById(dtoRequestAgendamento.cabeleireiraId())
                .orElseThrow(() -> new RegraDeNegocioException("Cabeleireira não encontrada"));

        if (cabeleireira.getCargos() != CargosUsuarios.CABELEIREIRA) {
            throw new RegraDeNegocioException("O usuário selecionado não é uma cabeleireira");
        }

        ModelServico servico = repositoryServico.findById(dtoRequestAgendamento.servicoId())
                .orElseThrow(() -> new RegraDeNegocioException("Serviço não encontrado"));

        ModelAgendamentos agendamento = new ModelAgendamentos();
        agendamento.setDataHora(dtoRequestAgendamento.dataHora());
        agendamento.setCliente(usuarioLogado);
        agendamento.setCabeleireira(cabeleireira);
        agendamento.setServico(servico);

        repositoryAgendamentos.save(agendamento);
        return new DtoResponseAgendamento(agendamento);
    }

}

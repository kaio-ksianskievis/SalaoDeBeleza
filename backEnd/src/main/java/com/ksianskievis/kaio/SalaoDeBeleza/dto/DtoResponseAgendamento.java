package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelAgendamentos;

import java.time.LocalDateTime;

public record DtoResponseAgendamento(
        Long id,
        LocalDateTime dataHora,
        Long clienteId,
        String nomeCliente,
        Long cabeleireiraId,
        String nomeCabeleireira,
        Long servicoId,
        String nomeServico
) {
    public DtoResponseAgendamento(ModelAgendamentos a) {
        this(
                a.getId(),
                a.getDataHora(),
                a.getCliente().getId(),
                a.getCliente().getNomeCompleto(),
                a.getCabeleireira().getId(),
                a.getCabeleireira().getNomeCompleto(),
                a.getServico().getId(),
                a.getServico().getNome()
        );
    }
}

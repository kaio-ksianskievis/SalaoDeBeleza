package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DtoRequestAgendamento(
        @NotNull()
        @Future()
        LocalDateTime dataHora,

        @NotNull()
        Long cabeleireiraId,

        @NotNull()
        Long servicoId
) {}
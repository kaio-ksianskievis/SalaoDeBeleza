package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;

public record DtoResponseUser(
        Long id,
        String nome,
        String email
) {
    public DtoResponseUser(ModelUser user) {
        this(
                user.getId(),
                user.getNomeCompleto(),
                user.getEmail()
        );
    }
}
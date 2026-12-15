package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import jakarta.validation.constraints.*;

public record DtoLogin(
        @NotNull @NotBlank
        String email,
        @NotNull @NotNull
        String senha
) {
    public DtoLogin(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }
}

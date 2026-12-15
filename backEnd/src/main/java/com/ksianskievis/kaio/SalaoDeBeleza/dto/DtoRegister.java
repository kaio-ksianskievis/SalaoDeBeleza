package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import com.ksianskievis.kaio.SalaoDeBeleza.model.CargosUsuarios;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DtoRegister(
        @NotNull @NotBlank @Email
        String email,
        @NotNull @NotNull @Size(min = 8)
        String senha,
        @NotNull @NotBlank
        String nomeCompleto,
        @NotNull
        CargosUsuarios cargos
) {
    public ModelUser transformToModelUser() {
        ModelUser user =  new ModelUser();
        user.setEmail(email);
        user.setSenha(senha);
        user.setNomeCompleto(nomeCompleto);
        user.setCargos(cargos);
        return user;
    }
}

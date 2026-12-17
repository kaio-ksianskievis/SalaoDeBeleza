package com.ksianskievis.kaio.SalaoDeBeleza.dto;


public record DtoErro(
        String campo,
        String erro
) {
    public DtoErro(String campo, String erro) {
        this.campo = campo;
        this.erro = erro;
    }
}

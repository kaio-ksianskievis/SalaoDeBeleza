package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelServico;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DtoServicos(
        @NotNull @NotBlank
        String nome,
        @NotNull @NotBlank @Size(min = 5)
        String descricao,
        @NotNull @Min(10)
        double preco
) {
    public ModelServico criarModel(){
        ModelServico modelServico = new ModelServico();
        modelServico.setNome(nome);
        modelServico.setDescricao(descricao);
        modelServico.setPreco(preco);
        return modelServico;
    }
}

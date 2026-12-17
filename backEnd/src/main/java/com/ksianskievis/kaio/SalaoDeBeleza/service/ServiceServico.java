package com.ksianskievis.kaio.SalaoDeBeleza.service;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoServicos;
import com.ksianskievis.kaio.SalaoDeBeleza.exception.RegraDeNegocioException;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelServico;
import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryServico;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceServico {

    private final RepositoryServico repositoryServico;

    public List<ModelServico> listarServicos(){
        return repositoryServico.findAll();
    }

    public ModelServico criarServico(DtoServicos dtoServico){
        ModelServico modelServico = dtoServico.criarModel();
        repositoryServico.save(modelServico);
        return modelServico;
    }

    public void deletarServico(Long id){
        if(repositoryServico.existsById(id)){
            repositoryServico.deleteById(id);
        }else{
            throw new RegraDeNegocioException("Nenhum servico foi encontrado");
        }
    }

    public ModelServico atualizarServico(Long id, DtoServicos dtoServicos){
        if(repositoryServico.existsById(id)){
            ModelServico modelServico = dtoServicos.criarModel();
            modelServico.setId(id);
            repositoryServico.save(modelServico);
            return modelServico;
        }else{
            throw new RegraDeNegocioException("Nenhum servico foi encontrado");
        }
    }
}

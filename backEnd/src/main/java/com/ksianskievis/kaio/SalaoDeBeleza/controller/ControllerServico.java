package com.ksianskievis.kaio.SalaoDeBeleza.controller;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoServicos;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelServico;
import com.ksianskievis.kaio.SalaoDeBeleza.service.ServiceServico;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@RequiredArgsConstructor
public class ControllerServico {

    private final ServiceServico serviceServico;

    @GetMapping("/oi")
    public ResponseEntity<List<ModelServico>> d() {
        return ResponseEntity.ok(serviceServico.listarServicos());
    }

    @PreAuthorize("hasRole('CABELEIREIRA')")
    @GetMapping
    public ResponseEntity<List<ModelServico>> listarServicos() {
        return ResponseEntity.ok(serviceServico.listarServicos());
    }

    @PreAuthorize("hasRole('CABELEIREIRA')")
    @PostMapping
    public ResponseEntity<ModelServico> salvarServico(@RequestBody @Valid DtoServicos DtoServicos){
        return ResponseEntity.ok(serviceServico.criarServico(DtoServicos));
    }

    @PreAuthorize("hasRole('CABELEIREIRA')")
    @PutMapping("/{id}")
    public  ResponseEntity<ModelServico> atualizarServico(@RequestBody @Valid DtoServicos DtoServicos, @PathVariable Long id){
        return ResponseEntity.ok(serviceServico.atualizarServico(id,DtoServicos));
    }

    @PreAuthorize("hasRole('CABELEIREIRA')")
    @DeleteMapping("{id}")
    public ResponseEntity<String> excluirServico( @PathVariable Long id){
        serviceServico.deletarServico(id);
        return ResponseEntity.ok("Serviço Deletado com sucesso!");
    }
}

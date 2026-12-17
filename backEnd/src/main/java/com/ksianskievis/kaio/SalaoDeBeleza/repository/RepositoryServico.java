package com.ksianskievis.kaio.SalaoDeBeleza.repository;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelServico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryServico extends JpaRepository<ModelServico, Long> {
    boolean existsById(Long id);
}

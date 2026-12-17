package com.ksianskievis.kaio.SalaoDeBeleza.repository;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelAgendamentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RepositoryAgendamentos extends JpaRepository<ModelAgendamentos, Long> {

    @Query("""
        SELECT a FROM ModelAgendamentos a
        WHERE a.cliente.id = :clienteId
          AND (:inicio IS NULL OR a.dataHora >= :inicio)
          AND (:fim IS NULL OR a.dataHora <= :fim)
        ORDER BY a.dataHora ASC
    """)
    List<ModelAgendamentos> buscarPorClienteEPeriodo(
            @Param("clienteId") Long clienteId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Query("""
        SELECT a FROM ModelAgendamentos a
        WHERE a.cabeleireira.id = :cabeleireiraId
          AND (:inicio IS NULL OR a.dataHora >= :inicio)
          AND (:fim IS NULL OR a.dataHora <= :fim)
        ORDER BY a.dataHora ASC
    """)
    List<ModelAgendamentos> buscarPorCabeleireiraEPeriodo(
            @Param("cabeleireiraId") Long cabeleireiraId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);
}
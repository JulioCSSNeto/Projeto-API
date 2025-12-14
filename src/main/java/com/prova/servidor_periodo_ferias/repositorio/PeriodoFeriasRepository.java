package com.prova.servidor_periodo_ferias.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prova.servidor_periodo_ferias.modelo.PeriodoFeriasModelo;

@Repository
public interface PeriodoFeriasRepository extends JpaRepository<PeriodoFeriasModelo, Long> {

    List<PeriodoFeriasModelo> findByServidorId(Long servidorId);
}

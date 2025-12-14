package com.prova.servidor_periodo_ferias.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prova.servidor_periodo_ferias.modelo.ServidorModelo;

@Repository
public  interface  ServidorRepositorio extends JpaRepository<ServidorModelo, Long>{
    
}

package com.prova.servidor_periodo_ferias.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prova.servidor_periodo_ferias.modelo.ServidorModelo;
import com.prova.servidor_periodo_ferias.repositorio.ServidorRepositorio;

@Service
public class ServidorServico {
    
    @Autowired
    private ServidorRepositorio servidorRepositorio;

    public ServidorModelo cadastrar(ServidorModelo servidor){
        return servidorRepositorio.save(servidor);
    }

}

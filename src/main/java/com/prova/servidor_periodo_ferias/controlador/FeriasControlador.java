package com.prova.servidor_periodo_ferias.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prova.servidor_periodo_ferias.dto.FeriasDetalheDto;
import com.prova.servidor_periodo_ferias.servico.FeriasServico;

@RestController
@RequestMapping("/ferias")
public class FeriasControlador {

    @Autowired
    private FeriasServico FeriasServico;
    
    @GetMapping("/{id}")
    public FeriasDetalheDto buscarPorId(@PathVariable Long id) {
        return FeriasServico.buscarPorId(id);
    }
}

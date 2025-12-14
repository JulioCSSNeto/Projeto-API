package com.prova.servidor_periodo_ferias.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prova.servidor_periodo_ferias.dto.FeriasResumoDto;
import com.prova.servidor_periodo_ferias.modelo.ServidorModelo;
import com.prova.servidor_periodo_ferias.servico.FeriasServico;
import com.prova.servidor_periodo_ferias.servico.ServidorServico;

@RestController
@RequestMapping("/servidor")
public class ServidorControlado {
    
    @Autowired
    private ServidorServico servidorServico;

    @Autowired
    private FeriasServico FeriasServico;

    @PostMapping("/cadastrar")
    public ResponseEntity<ServidorModelo> cadastrarServidor(@RequestBody ServidorModelo servidor){
        return ResponseEntity.ok(servidorServico.cadastrar(servidor));
    }

    @GetMapping("/{id}/ferias")
    public List<FeriasResumoDto> listarFerias(@PathVariable Long id) {
        return FeriasServico.listarPorServidor(id);
    }
}

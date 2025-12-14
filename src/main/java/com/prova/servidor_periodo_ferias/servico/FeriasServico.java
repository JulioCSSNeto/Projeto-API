package com.prova.servidor_periodo_ferias.servico;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prova.servidor_periodo_ferias.dto.FeriasDetalheDto;
import com.prova.servidor_periodo_ferias.dto.FeriasResumoDto;
import com.prova.servidor_periodo_ferias.modelo.PagamentoModelo;
import com.prova.servidor_periodo_ferias.modelo.PeriodoFeriasModelo;
import com.prova.servidor_periodo_ferias.repositorio.PeriodoFeriasRepository;

@Service
public class FeriasServico {

        @Autowired
        private PeriodoFeriasRepository periodoFeriasRepository;

        public List<FeriasResumoDto> listarPorServidor(Long idServidor) {
                return periodoFeriasRepository.findByServidorId(idServidor)
                                .stream()
                                .map(ferias -> new FeriasResumoDto(
                                                ferias.getId(),
                                                ferias.getDataInicio().getYear(),
                                                ferias.getDataInicio(),
                                                ferias.getDataFim(),
                                                ferias.getStatus().getDescricao()))
                                .toList();
        }

        public FeriasDetalheDto buscarPorId(Long id) {
                PeriodoFeriasModelo ferias = periodoFeriasRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Férias não encontradas"));

                PagamentoModelo pag = ferias.getPagamento();

                return new FeriasDetalheDto(
                                ferias.getId(),
                                ferias.getDataInicio(),
                                ferias.getDataFim(),
                                ferias.getStatus().getDescricao(),
                                ferias.getObservacao(),
                                pag != null ? pag.getId() : null,
                                pag != null ? pag.getValorPagamento() : null,
                                pag != null ? pag.getDataPagamento() : null,
                                pag != null ? pag.getTipoPagamento().getDescricao() : null,
                                pag != null ? pag.getPago().getDescricao() : null);
        }

}

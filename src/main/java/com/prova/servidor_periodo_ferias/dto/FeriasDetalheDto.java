package com.prova.servidor_periodo_ferias.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FeriasDetalheDto(
    Long idPeriodoFerias,
    LocalDate dataInicio,
    LocalDate dataFim,
    String situacao,
    String obsFerias,
    Long idPagamento,
    BigDecimal vlPagamento,
    LocalDate dataPagamento,
    String tipoPagamento,
    String situacaoPagamento
) {}
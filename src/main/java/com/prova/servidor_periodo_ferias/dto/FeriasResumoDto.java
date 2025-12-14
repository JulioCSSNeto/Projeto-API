package com.prova.servidor_periodo_ferias.dto;

import java.time.LocalDate;

public record FeriasResumoDto(
     Long idPeriodoFerias,
     Integer ano,
     LocalDate dataInicio,
     LocalDate dataFim,
     String situacao
) {} 
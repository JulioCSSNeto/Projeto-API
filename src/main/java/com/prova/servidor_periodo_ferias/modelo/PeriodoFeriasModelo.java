package com.prova.servidor_periodo_ferias.modelo;

import java.time.LocalDate;

import com.prova.servidor_periodo_ferias.enumerador.SimNaoEnumerador;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "TB_PERIODO_FERIAS")
@Getter
public class PeriodoFeriasModelo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PERIODO_FERIAS")
    private Long id;

    @Column(name = "DT_INICIO_FERIAS", nullable = false)
    private LocalDate dataInicio;

    @Column(name = "DT_FIM_FERIAS", nullable = false)
    private LocalDate dataFim;

    @Column(name = "QTD_DIAS", nullable = false)
    private Integer quantidadeDias;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "FL_STATUS", nullable = false)
    private SimNaoEnumerador status;

    @Column(name = "DS_OBS_FERIAS", length = 200)
    private String observacao;

    @ManyToOne
    @JoinColumn(name = "ID_SERVIDOR", nullable = false)
    private ServidorModelo servidor;

    @OneToOne(mappedBy = "periodoFerias")
    private PagamentoModelo pagamento;

}

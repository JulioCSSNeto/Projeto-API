package com.prova.servidor_periodo_ferias.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.prova.servidor_periodo_ferias.enumerador.SimNaoEnumerador;
import com.prova.servidor_periodo_ferias.enumerador.TipoPagamentoEnumerador;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "TB_PAGAMENTO")
@Getter
public class PagamentoModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PAGAMENTO")
    private Long id;

    @Column(name = "VL_PAGAMENTO", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorPagamento;

    @Column(name = "DT_PAGAMENTO")
    private LocalDate dataPagamento;

    @Column(name = "DS_OBS_PAGAMENTO", length = 200)
    private String observacao;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "FL_PAGAMENTO", nullable = false)
    private SimNaoEnumerador pago;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "TIPO_PAGAMENTO", nullable = false)
    private TipoPagamentoEnumerador tipoPagamento;

    @OneToOne
    @JoinColumn(name = "ID_PERIODO_FERIAS")
    private PeriodoFeriasModelo periodoFerias;
}

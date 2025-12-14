package com.prova.servidor_periodo_ferias.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "TB_SERVIDOR")
public class ServidorModelo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SERVIDOR")
    private Long id;

    @Column(name = "NM_SERVIDOR", nullable = false)
    private String nome;

    @Column(name = "DOCUMENTO_SERVIDOR", nullable = false)
    private String documento;

    @Column(name = "DT_CONTRATACAO", nullable = false)
    private LocalDate dataContratacao;
}

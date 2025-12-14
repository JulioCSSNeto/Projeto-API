package com.prova.servidor_periodo_ferias.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "TB_USUARIO")
@Getter
public class UsuarioModelo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_USUARIO")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ID_SERVIDOR", nullable = false)
    private ServidorModelo servidor;

    @Column(name = "NM_LOGIN", nullable = false, length = 45)
    private String login;

    @Column(name = "SENHA", nullable = false, length = 255)
    private String senha;

    @Column(name = "FL_EXTERNO", nullable = false)
    private Boolean externo;
}

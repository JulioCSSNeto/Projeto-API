package com.prova.servidor_periodo_ferias.enumerador;

import lombok.Getter;

@Getter
public enum SimNaoEnumerador {
    NAO(0, "Não"),
    SIM(1, "Sim");

    private final int codigo;
    private final String descricao;

    SimNaoEnumerador(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public static SimNaoEnumerador getByCodigo(int codigo) {
        for (SimNaoEnumerador valor : SimNaoEnumerador.values()) {
            if (valor.getCodigo() == codigo) {
                return valor;
            }
        }
        return null;
    }
}

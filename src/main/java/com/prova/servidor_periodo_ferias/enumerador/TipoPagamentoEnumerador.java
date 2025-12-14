package com.prova.servidor_periodo_ferias.enumerador;

import lombok.Getter;

@Getter
public enum TipoPagamentoEnumerador {
    SALARIO(1, "Salário"),
    BONUS(2, "Bônus"),
    COMISSAO(3, "Comissão");


    private final int codigo;
    private final String descricao;

    TipoPagamentoEnumerador(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public static TipoPagamentoEnumerador converter(int codigo) {
        for (TipoPagamentoEnumerador tipo : TipoPagamentoEnumerador.values()) {
            if (tipo.getCodigo() == codigo) {
                return tipo;
            }
        }
        return null; 
    }

}

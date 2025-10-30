package br.com.emmanuel.projeto.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoContaEnum {
    CORRENTE("Conta Corrente"),
    POUPANCA("Conta Poupança"),
    SALARIO("Conta Salário"),
    INVESTIMENTO("Conta Investimento");

    private final String descricao;


}

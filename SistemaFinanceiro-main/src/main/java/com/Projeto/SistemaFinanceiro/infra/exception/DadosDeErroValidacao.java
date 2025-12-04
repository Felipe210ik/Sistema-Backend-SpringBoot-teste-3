package com.Projeto.SistemaFinanceiro.infra.exception;

import org.springframework.validation.FieldError;

public record DadosDeErroValidacao(String campo, String mensagem) {
    public DadosDeErroValidacao(FieldError erro){
        this(erro.getField(), erro.getDefaultMessage());

    }
}

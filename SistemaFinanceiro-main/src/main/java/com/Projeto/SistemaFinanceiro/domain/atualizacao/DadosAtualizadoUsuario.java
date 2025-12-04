package com.Projeto.SistemaFinanceiro.domain.atualizacao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizadoUsuario(
        @NotNull
        Long id,
        String login,
        String senha) {
}

package com.Projeto.SistemaFinanceiro.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario(

        @NotBlank(message = "Login é Obrigatorio!")
        String login,
        @NotBlank(message = "senha é obrigatoria!")
        String senha

) {
}

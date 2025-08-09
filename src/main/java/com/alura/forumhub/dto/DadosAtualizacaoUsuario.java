package com.alura.forumhub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoUsuario(

        String nome,
        @Email String email,
        @Size(min = 6) String senha
) {}

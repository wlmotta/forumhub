package com.alura.forumhub.dto;


import com.alura.forumhub.model.Usuario;

public record DadosUsuarioDetalhado(

        Long id,
        String nome,
        String email,
        boolean ativo
) {
    public DadosUsuarioDetalhado(Usuario usuario) {
        this(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getAtivo());
    }
}

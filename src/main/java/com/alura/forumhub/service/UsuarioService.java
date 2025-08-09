package com.alura.forumhub.service;

import com.alura.forumhub.dto.*;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public DadosUsuarioDetalhado registrar(DadosRegistroUsuario dados) {
        if (repository.existsByEmail(dados.email())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        var usuario = new Usuario();
        usuario.setNome(dados.nome());
        usuario.setEmail(dados.email());
        usuario.setSenha(passwordEncoder.encode(dados.senha()));
        usuario.setAtivo(true);

        repository.save(usuario);
        return new DadosUsuarioDetalhado(usuario);
    }

    public DadosUsuarioDetalhado detalhar(Long id) {
        var usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return new DadosUsuarioDetalhado(usuario);
    }

    public DadosUsuarioDetalhado buscarUsuarioLogado() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var email = authentication.getName();

        var usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return new DadosUsuarioDetalhado(usuario);
    }
}
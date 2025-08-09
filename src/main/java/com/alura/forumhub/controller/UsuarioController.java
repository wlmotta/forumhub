package com.alura.forumhub.controller;

import com.alura.forumhub.dto.*;
import com.alura.forumhub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<DadosUsuarioDetalhado> registrar(
            @RequestBody @Valid DadosRegistroUsuario dados,
            UriComponentsBuilder uriBuilder) {

        DadosUsuarioDetalhado usuario = usuarioService.registrar(dados);
        URI uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuario.id()).toUri();
        return ResponseEntity.created(uri).body(usuario);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DadosUsuarioDetalhado> detalhar(@PathVariable Long id) {
        var usuario = usuarioService.detalhar(id);
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/me")
    public ResponseEntity<DadosUsuarioDetalhado> meusDados() {
        var usuario = usuarioService.buscarUsuarioLogado();
        return ResponseEntity.ok(usuario);
    }
}
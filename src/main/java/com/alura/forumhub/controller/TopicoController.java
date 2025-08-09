package com.alura.forumhub.controller;

import com.alura.forumhub.dto.TopicoDTO;
import com.alura.forumhub.dto.TopicoResponseDTO;
import com.alura.forumhub.service.TopicoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoResponseDTO> cadastrar(
            @RequestBody @Valid TopicoDTO dto,
            UriComponentsBuilder uriBuilder) {

        TopicoResponseDTO topico = topicoService.cadastrar(dto);
        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.id()).toUri();
        return ResponseEntity.created(uri).body(topico);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listar(
            @RequestParam(required = false) String nomeCurso,
            @PageableDefault(size = 10, sort = {"dataCriacao"}) Pageable paginacao) {

        Page<TopicoResponseDTO> topicos = topicoService.listar(nomeCurso, paginacao);
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> detalhar(@PathVariable Long id) {
        TopicoResponseDTO topico = topicoService.detalhar(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid TopicoDTO dto,
            // Injetamos o objeto Authentication aqui
            Authentication authentication) {

        // Obtém o email do usuário logado
        String emailUsuarioLogado = authentication.getName();
        // Passa o ID do tópico, o DTO e o email do usuário para o serviço
        TopicoResponseDTO topico = topicoService.atualizar(id, dto, emailUsuarioLogado);
        return ResponseEntity.ok(topico);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> excluir(
            @PathVariable Long id,
            // Injetamos o objeto Authentication aqui
            Authentication authentication) {

        // Obtém o email do usuário logado
        String emailUsuarioLogado = authentication.getName();
        // Passa o ID do tópico e o email do usuário para o serviço
        topicoService.excluir(id, emailUsuarioLogado);
        return ResponseEntity.noContent().build();
    }
}

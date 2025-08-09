package com.alura.forumhub.service;

import com.alura.forumhub.dto.TopicoDTO;
import com.alura.forumhub.dto.TopicoResponseDTO;
import com.alura.forumhub.model.*;
import com.alura.forumhub.repository.CursoRepository;
import com.alura.forumhub.repository.TopicoRepository;
import com.alura.forumhub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    public TopicoResponseDTO cadastrar(TopicoDTO dto) {
        if (topicoRepository.existsByTituloAndMensagem(dto.titulo(), dto.mensagem())) {
            throw new IllegalArgumentException("Tópico com mesmo título e mensagem já existe");
        }

        Usuario autor = usuarioRepository.findById(dto.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor não encontrado"));

        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());
        topico.setAutor(autor);
        topico.setCurso(curso);
        topico.setStatus(StatusTopico.NAO_RESPONDIDO);

        topicoRepository.save(topico);

        return convertToDTO(topico);
    }

    public Page<TopicoResponseDTO> listar(String nomeCurso, Pageable paginacao) {
        if (nomeCurso == null) {
            return topicoRepository.findAll(paginacao)
                    .map(this::convertToDTO);
        }
        return topicoRepository.findByCursoNome(nomeCurso, paginacao)
                .map(this::convertToDTO);
    }

    public TopicoResponseDTO detalhar(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));
        return convertToDTO(topico);
    }

    @Transactional
    public TopicoResponseDTO atualizar(Long id, TopicoDTO dto, String emailUsuarioLogado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        Usuario usuarioLogado = usuarioRepository.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> new AccessDeniedException("Usuário não autenticado"));

        if (!isAutorOuAdmin(topico, usuarioLogado)) {
            throw new AccessDeniedException("Você não tem permissão para atualizar este tópico");
        }

        if (!Objects.equals(dto.autorId(), topico.getAutor().getId())) {
            throw new AccessDeniedException("Não é permitido alterar o autor do tópico");
        }

        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));

        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());
        topico.setCurso(curso);

        topicoRepository.save(topico);

        return convertToDTO(topico);
    }

    @Transactional
    public void excluir(Long id, String emailUsuarioLogado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        Usuario usuarioLogado = usuarioRepository.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> new AccessDeniedException("Usuário não autenticado"));

        if (!isAutorOuAdmin(topico, usuarioLogado)) {
            throw new AccessDeniedException("Você não tem permissão para excluir este tópico");
        }

        topicoRepository.deleteById(id);
    }

    private boolean isAutorOuAdmin(Topico topico, Usuario usuario) {
        return usuario.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_ADMIN"::equals) ||
                topico.getAutor().getId().equals(usuario.getId());
    }

    private TopicoResponseDTO convertToDTO(Topico topico) {
        return new TopicoResponseDTO(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome()
        );
    }
}
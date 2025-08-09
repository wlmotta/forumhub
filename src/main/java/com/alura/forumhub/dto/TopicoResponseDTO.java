package com.alura.forumhub.dto;

import com.alura.forumhub.model.StatusTopico;
import java.time.LocalDateTime;

public record TopicoResponseDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String autor,
        String curso

) {}

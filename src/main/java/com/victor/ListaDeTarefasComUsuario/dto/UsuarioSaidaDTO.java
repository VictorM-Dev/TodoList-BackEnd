package com.victor.ListaDeTarefasComUsuario.dto;

import java.util.UUID;

public record UsuarioSaidaDTO (
        UUID usuarioId,
        String usuarioNomeDeAcesso,
        String usuarioNome
){}

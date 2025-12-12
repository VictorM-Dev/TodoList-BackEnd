package com.victor.ListaDeTarefasComUsuario.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioLoginDTO(
        @NotBlank(message = "O nome de acesso não pode ser vazio!")
        String usuarioNomeDeAcesso,
        @NotBlank(message = "A senha do usuário não pode ser vazia!")
        String usuarioSenha
) {}

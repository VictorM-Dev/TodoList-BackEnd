package com.victor.ListaDeTarefasComUsuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioCadastroDTO(
        @NotBlank(message = "O nome de acesso não pode ser vazio!")
        @Size(min = 6, max = 20, message = "O nome de acesso deve ter entre 6 e 20 caracteres!")
        @Pattern(regexp = "^\\S*$", message = "Não pode conter espaços")
        String usuarioNomeDeAcesso,
        @NotBlank(message = "A senha do usuário não pode ser vazia!")
        @Size(min = 6, max = 14, message = "A senha de acesso deve ter entre 6 e 14 caracteres!")
        String usuarioSenha,
        @NotBlank(message = "O nome não pode ser vazio")
        String usuarioNome
) {}
package com.victor.ListaDeTarefasComUsuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaEntradaDTO(
        @NotBlank(message = "A tarefa não pode ser vazia")
        String tarefaDescricao,
        @NotBlank(message = "A prioridade não pode ser vazia")
        @Size(max = 40, message = "A prioridade não pode passar de 40 caracteres")
        String tarefaPrioridade
) {}

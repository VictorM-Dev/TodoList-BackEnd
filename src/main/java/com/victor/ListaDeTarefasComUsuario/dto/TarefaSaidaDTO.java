package com.victor.ListaDeTarefasComUsuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaSaidaDTO (
        Long tarefaId,
        @NotBlank(message = "A tarefa não pode ser vazia")
        String tarefaDescricao,
        boolean tarefaFeita,
        @NotBlank(message = "A prioridade não pode ser vazia")
        @Size(max = 40, message = "A prioridade não pode passar de 40 caracteres")
        String tarefaPrioridade
){}

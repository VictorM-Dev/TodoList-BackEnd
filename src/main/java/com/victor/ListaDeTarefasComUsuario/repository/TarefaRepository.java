package com.victor.ListaDeTarefasComUsuario.repository;

import com.victor.ListaDeTarefasComUsuario.model.Tarefa;
import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByUsuarioAndTarefaPrioridadeContaining(Usuario usuario, String tarefaPrioridade);
}

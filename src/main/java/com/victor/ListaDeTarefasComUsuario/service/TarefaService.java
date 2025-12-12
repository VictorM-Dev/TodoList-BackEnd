package com.victor.ListaDeTarefasComUsuario.service;

import com.victor.ListaDeTarefasComUsuario.dto.TarefaEntradaDTO;
import com.victor.ListaDeTarefasComUsuario.dto.TarefaSaidaDTO;
import com.victor.ListaDeTarefasComUsuario.exceptions.TarefaNaoEncontradaException;
import com.victor.ListaDeTarefasComUsuario.exceptions.UsuarioNaoEncontradoException;
import com.victor.ListaDeTarefasComUsuario.model.Tarefa;
import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import com.victor.ListaDeTarefasComUsuario.repository.TarefaRepository;
import com.victor.ListaDeTarefasComUsuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TarefaService {
    private TarefaRepository tarefaRepository;
    private UsuarioRepository usuarioRepository;
    public TarefaService(TarefaRepository tarefaRepository, UsuarioRepository usuarioRepository){
        this.tarefaRepository = tarefaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private Usuario buscarUsuarioPorToken(String token){
        Usuario usuarioNoBanco = usuarioRepository.findByUsuarioToken(token)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado!"));

        return usuarioNoBanco;
    }

    public TarefaSaidaDTO cadastrarTarefa(String token, TarefaEntradaDTO tarefaEntradaDTO){
        Usuario usuarioNoBanco = buscarUsuarioPorToken(token);

        Tarefa novaTarefa = new Tarefa(tarefaEntradaDTO.tarefaDescricao(), tarefaEntradaDTO.tarefaPrioridade());
        novaTarefa.setUsuario(usuarioNoBanco);

        tarefaRepository.save(novaTarefa);

        TarefaSaidaDTO tarefaSaidaDTO =
                new TarefaSaidaDTO(novaTarefa.getTarefaId(), novaTarefa.getTarefaDescricao(),
                        novaTarefa.isTarefaFeita(), novaTarefa.getTarefaPrioridade());


        return tarefaSaidaDTO;
    }

    // Métodos de exibição
    private List<TarefaSaidaDTO> converterParaDTO(List<Tarefa> tarefasDoUsuario){
        List<TarefaSaidaDTO> tarefasDoUsuarioDTO = new ArrayList<>();

        for(Tarefa tarefa : tarefasDoUsuario){
            TarefaSaidaDTO tarefaSaidaDTO = new TarefaSaidaDTO(tarefa.getTarefaId(), tarefa.getTarefaDescricao(),
                    tarefa.isTarefaFeita(), tarefa.getTarefaPrioridade());

            tarefasDoUsuarioDTO.add(tarefaSaidaDTO);
        }

        return tarefasDoUsuarioDTO;
    }

    public List<TarefaSaidaDTO> exibirTodasAsTarefas(String token){
        Usuario usuarioNoBanco = buscarUsuarioPorToken(token);

        List<Tarefa> tarefasDoUsuario = usuarioNoBanco.getTarefas();

        return converterParaDTO(tarefasDoUsuario);
    }

    public List<TarefaSaidaDTO> exibirTarefasPorPrioridade(String token, String tarefaPrioridade){
        Usuario usuarioNoBanco = buscarUsuarioPorToken(token);

        List<Tarefa> tarefasDoUsuarioPorPrioridade = tarefaRepository.findByUsuarioAndTarefaPrioridadeContaining(usuarioNoBanco, tarefaPrioridade);

        return converterParaDTO(tarefasDoUsuarioPorPrioridade);
    }

    public void deletarTarefa(String token, Long Id){
        Usuario usuarioNoBanco = buscarUsuarioPorToken(token);
        Tarefa tarefaDoBanco = tarefaRepository.findById(Id)
                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada!"));

        if(!usuarioNoBanco.equals(tarefaDoBanco.getUsuario())){
            throw new TarefaNaoEncontradaException("Tarefa não encontrada!");
        }

        tarefaRepository.deleteById(Id);
    }

    public TarefaSaidaDTO atualizarTarefa(String token, TarefaSaidaDTO tarefaSaidaDTO){
        Usuario usuarioNoBanco = buscarUsuarioPorToken(token);
        Tarefa tarefaDoBanco = tarefaRepository.findById(tarefaSaidaDTO.tarefaId())
                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada!"));

        if(!usuarioNoBanco.equals(tarefaDoBanco.getUsuario())){
            throw new TarefaNaoEncontradaException("Tarefa não encontrada!");
        }

        tarefaDoBanco.setTarefaFeita(tarefaSaidaDTO.tarefaFeita());
        tarefaDoBanco.setTarefaDescricao(tarefaSaidaDTO.tarefaDescricao());
        tarefaDoBanco.setTarefaPrioridade(tarefaSaidaDTO.tarefaPrioridade());

        tarefaDoBanco = tarefaRepository.save(tarefaDoBanco);

        return tarefaSaidaDTO;
    }
}

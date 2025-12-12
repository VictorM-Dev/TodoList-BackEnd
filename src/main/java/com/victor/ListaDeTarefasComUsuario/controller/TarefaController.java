package com.victor.ListaDeTarefasComUsuario.controller;

import com.victor.ListaDeTarefasComUsuario.dto.TarefaEntradaDTO;
import com.victor.ListaDeTarefasComUsuario.dto.TarefaSaidaDTO;
import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import com.victor.ListaDeTarefasComUsuario.service.TarefaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas/privado")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class TarefaController {
    private TarefaService tarefaService;
    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    private String extracaoToken(HttpServletRequest request){
        Usuario usuarioNoBanco = (Usuario) request.getAttribute("usuario");
        return usuarioNoBanco.getUsuarioToken();
    }

    @PostMapping("/criarTarefa")
    public ResponseEntity<TarefaSaidaDTO> criarTarefa(HttpServletRequest request, @Valid @RequestBody TarefaEntradaDTO tarefaEntradaDTO){
        String token = extracaoToken(request);
        TarefaSaidaDTO tarefaSaidaDTO = tarefaService.cadastrarTarefa(token, tarefaEntradaDTO);
        return ResponseEntity.ok(tarefaSaidaDTO);
    }

    @GetMapping("/exibirTodas")
    public ResponseEntity<List<TarefaSaidaDTO>> exibirTodas(HttpServletRequest request){
        String token = extracaoToken(request);
        List<TarefaSaidaDTO> tarefaSaidaDTO = tarefaService.exibirTodasAsTarefas(token);
        return ResponseEntity.ok(tarefaSaidaDTO);
    }

    @GetMapping("/exibir/{prioridade}")
    public ResponseEntity<List<TarefaSaidaDTO>> exibirPorPrioridade(HttpServletRequest request, @PathVariable String prioridade){
        String token = extracaoToken(request);
        List<TarefaSaidaDTO> tarefaSaidaDTO = tarefaService.exibirTarefasPorPrioridade(token, prioridade);
        return ResponseEntity.ok(tarefaSaidaDTO);
    }

    @PutMapping("/atualizarTarefa")
    public ResponseEntity<TarefaSaidaDTO> atualizarTarefa(HttpServletRequest request, @Valid @RequestBody TarefaSaidaDTO tarefaSaidaDTO){
        String token = extracaoToken(request);
        return ResponseEntity.ok(tarefaService.atualizarTarefa(token, tarefaSaidaDTO));
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarTarefa(HttpServletRequest request, @PathVariable Long id){
        String token = extracaoToken(request);
        tarefaService.deletarTarefa(token, id);
        return ResponseEntity.ok().build();
    }

}

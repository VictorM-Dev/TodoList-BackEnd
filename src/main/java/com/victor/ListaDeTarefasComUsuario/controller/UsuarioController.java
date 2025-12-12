package com.victor.ListaDeTarefasComUsuario.controller;

import com.victor.ListaDeTarefasComUsuario.dto.UsuarioCadastroDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioLoginDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioSaidaDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioTokenDTO;
import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import com.victor.ListaDeTarefasComUsuario.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class UsuarioController {
    private UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/publico/cadastrar")
    public ResponseEntity<Usuario> cadastrarUsuario(@Valid @RequestBody UsuarioCadastroDTO usuarioCadastroDTO){
        Usuario usuario = usuarioService.cadastrarUsuario(usuarioCadastroDTO);

        usuario.setUsuarioSenha(null);

        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/publico/login")
    public ResponseEntity<UsuarioTokenDTO> loginUsuario(@Valid @RequestBody UsuarioLoginDTO usuarioLoginDTO){
        UsuarioTokenDTO usuarioTokenDTO = usuarioService.loginUsuario(usuarioLoginDTO);
        return ResponseEntity.ok(usuarioTokenDTO);
    }

    @GetMapping("/privado/exibir")
    public ResponseEntity<UsuarioSaidaDTO> exibirUsuario(HttpServletRequest request){
        Usuario usuarioNoBanco = (Usuario) request.getAttribute("usuario");

        UsuarioSaidaDTO usuarioSaidaDTO = new UsuarioSaidaDTO(
                usuarioNoBanco.getUsuarioId(),
                usuarioNoBanco.getUsuarioNomeDeAcesso(),
                usuarioNoBanco.getUsuarioNome()
        );

        return ResponseEntity.ok(usuarioSaidaDTO);
    }

    @PutMapping("/privado/atualizar")
    public ResponseEntity<UsuarioSaidaDTO> atualizarUsuario(@Valid @RequestBody UsuarioCadastroDTO usuarioCadastroDTO){
        UsuarioSaidaDTO usuarioSaidaDTO = usuarioService.atualizarUsuario(usuarioCadastroDTO);

        return ResponseEntity.ok(usuarioSaidaDTO);
    }

    @DeleteMapping("/privado/delete")
    public ResponseEntity<Void> deletarUsuario(HttpServletRequest request){
        Usuario usuarioNoBanco = (Usuario) request.getAttribute("usuario");
        usuarioService.deletarUsuario(usuarioNoBanco.getUsuarioId());
        return ResponseEntity.ok().build();
    }
}

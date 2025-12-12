package com.victor.ListaDeTarefasComUsuario.service;

import com.victor.ListaDeTarefasComUsuario.dto.UsuarioCadastroDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioLoginDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioSaidaDTO;
import com.victor.ListaDeTarefasComUsuario.dto.UsuarioTokenDTO;
import com.victor.ListaDeTarefasComUsuario.exceptions.CredenciaisInvalidasException;
import com.victor.ListaDeTarefasComUsuario.exceptions.UsuarioNaoEncontradoException;
import com.victor.ListaDeTarefasComUsuario.exceptions.UsuarioNomeDeAcessoDuplicadoException;
import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import com.victor.ListaDeTarefasComUsuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioService {
    private UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    // Privado
    public Usuario exibirUsuario(UUID usuarioId){
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado!"));
    }

    public Usuario cadastrarUsuario(UsuarioCadastroDTO usuarioCadastroDTO){
        Optional<Usuario> usuarioNoBanco = usuarioRepository.findByUsuarioNomeDeAcesso(usuarioCadastroDTO.usuarioNomeDeAcesso());
        if(usuarioNoBanco.isPresent()){
            throw new UsuarioNomeDeAcessoDuplicadoException("Já existe um usuário com esse nome de acesso!");
        }
        Usuario novoUsuario =
                new Usuario(usuarioCadastroDTO.usuarioNomeDeAcesso(), usuarioCadastroDTO.usuarioSenha(), usuarioCadastroDTO.usuarioNome());

        return usuarioRepository.save(novoUsuario);
    }

    public UsuarioTokenDTO loginUsuario(UsuarioLoginDTO usuarioLoginDTO){
        Usuario usuarioNoBanco = usuarioRepository.findByUsuarioNomeDeAcesso(usuarioLoginDTO.usuarioNomeDeAcesso())
                .orElseThrow(() -> new CredenciaisInvalidasException("Credenciais inválidas!"));

        if(!usuarioNoBanco.getUsuarioSenha().equals(usuarioLoginDTO.usuarioSenha())){
            throw new CredenciaisInvalidasException("Credenciais inválidas!");
        }

        String token = UUID.randomUUID().toString();
        usuarioNoBanco.setUsuarioToken(token);

        usuarioRepository.save(usuarioNoBanco);

        return new UsuarioTokenDTO(token);
    }

    // Privado
    public UsuarioSaidaDTO atualizarUsuario(UsuarioCadastroDTO usuarioCadastroDTO){
        Usuario usuarioNoBanco = usuarioRepository.findByUsuarioNomeDeAcesso(usuarioCadastroDTO.usuarioNomeDeAcesso())
                .orElseThrow(() -> new CredenciaisInvalidasException("Credenciais inválidas!"));

        usuarioNoBanco.setUsuarioSenha(usuarioCadastroDTO.usuarioSenha());
        usuarioNoBanco.setUsuarioNome(usuarioCadastroDTO.usuarioNome());

        UsuarioSaidaDTO usuarioSaidaDTO = new UsuarioSaidaDTO(
                usuarioNoBanco.getUsuarioId(),
                usuarioNoBanco.getUsuarioNomeDeAcesso(),
                usuarioNoBanco.getUsuarioNome()
        );

        usuarioRepository.save(usuarioNoBanco);

        return usuarioSaidaDTO;
    }

    // Privado
    public void deletarUsuario(UUID usuarioId){
        exibirUsuario(usuarioId);
        usuarioRepository.deleteById(usuarioId);
    }
}

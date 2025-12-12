package com.victor.ListaDeTarefasComUsuario.repository;

import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
    Optional<Usuario> findByUsuarioNomeDeAcesso(String usuarioNomeDeAcesso);
    Optional<Usuario> findByUsuarioToken(String token);
}

package com.victor.ListaDeTarefasComUsuario.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID usuarioId;

    @Column(nullable = false, unique = true)
    private String usuarioNomeDeAcesso;

    @Column(nullable = false)
    private String usuarioSenha;

    @Column(nullable = false)
    private String usuarioNome;

    private String usuarioToken;

    public Usuario() {}
    public Usuario(String usuarioNomeDeAcesso, String usuarioSenha, String usuarioNome) {
        this.usuarioNomeDeAcesso = usuarioNomeDeAcesso;
        this.usuarioSenha = usuarioSenha;
        this.usuarioNome = usuarioNome;
    }

    public String getUsuarioNomeDeAcesso() {
        return usuarioNomeDeAcesso;
    }

    public void setUsuarioNomeDeAcesso(String usuarioNomeDeAcesso) {
        this.usuarioNomeDeAcesso = usuarioNomeDeAcesso;
    }

    public UUID getUsuarioId() {
        return usuarioId;
    }

    public String getUsuarioSenha() {
        return usuarioSenha;
    }

    public void setUsuarioSenha(String usuarioSenha) {
        this.usuarioSenha = usuarioSenha;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getUsuarioToken() {
        return usuarioToken;
    }

    public void setUsuarioToken(String usuarioToken) {
        this.usuarioToken = usuarioToken;
    }

    // Relacionamentos
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Tarefa> tarefas;

    public List<Tarefa> getTarefas() {
        return tarefas;
    }

    public void setTarefas(List<Tarefa> tarefas) {
        this.tarefas = tarefas;
    }
}

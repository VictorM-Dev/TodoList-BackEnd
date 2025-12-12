package com.victor.ListaDeTarefasComUsuario.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tarefa")
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tarefaId;

    @Column(nullable = false)
    private String tarefaDescricao;

    private boolean tarefaFeita;

    @Column(nullable = false)
    private String tarefaPrioridade;

    public Tarefa() {}
    public Tarefa(String tarefaDescricao, String tarefaPrioridade) {
        this.tarefaDescricao = tarefaDescricao;
        this.tarefaPrioridade = tarefaPrioridade;
    }

    public Long getTarefaId() {
        return tarefaId;
    }

    public String getTarefaDescricao() {
        return tarefaDescricao;
    }

    public void setTarefaDescricao(String tarefaDescricao) {
        this.tarefaDescricao = tarefaDescricao;
    }

    public boolean isTarefaFeita() {
        return tarefaFeita;
    }

    public void setTarefaFeita(boolean tarefaFeita) {
        this.tarefaFeita = tarefaFeita;
    }

    public String getTarefaPrioridade() {
        return tarefaPrioridade;
    }

    public void setTarefaPrioridade(String tarefaPrioridade) {
        this.tarefaPrioridade = tarefaPrioridade;
    }

    // Relacionamentos
    @ManyToOne
    @JoinColumn(name = "usuarioId")
    private Usuario usuario;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}

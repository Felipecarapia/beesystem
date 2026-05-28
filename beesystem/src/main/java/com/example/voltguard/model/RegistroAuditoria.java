package com.example.voltguard.model;

import java.time.LocalDateTime;

import com.example.voltguard.enums.TipoAcaoAuditoria;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "registros_auditoria")
public class RegistroAuditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAcaoAuditoria acao;

    @Column(name = "data_hora", nullable = false, updatable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false, length = 1000)
    private String descricao;

    protected RegistroAuditoria() {
    }

    public RegistroAuditoria(Usuario usuario, TipoAcaoAuditoria acao) {
        validarUsuario(usuario);
        validarAcao(acao);
        this.usuario = usuario;
        this.acao = acao;
        this.dataHora = LocalDateTime.now();
        this.descricao = usuario.getNome() + " realizou ação " + acao;
    }

    @PrePersist
    public void prePersist() {
        if (this.dataHora == null) {
            this.dataHora = LocalDateTime.now();
        }
        if (this.descricao == null && usuario != null && acao != null) {
            this.descricao = usuario.getNome() + " realizou ação " + acao;
        }
    }

    public Integer getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public TipoAcaoAuditoria getAcao() {
        return acao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    private void validarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario estar vazio");
        }
    }

    private void validarAcao(TipoAcaoAuditoria acao) {
        if (acao == null) {
            throw new IllegalArgumentException("A ação estar vazia");
        }
    }
}

package com.example.voltguard.model;

import java.time.LocalDateTime;

import com.example.voltguard.enums.TipoAcaoAuditoria;

public class RegistroAuditoria {
    private int id;
    private Usuario usuario;
    private TipoAcaoAuditoria acao;
    private LocalDateTime dataHora;
    private String descricao;


    //aqui é o construtor então eu preciso verificar o usuario e a ação que ele fez para gerar a descrição da auditoria 
    public RegistroAuditoria (Usuario usuario, TipoAcaoAuditoria acao){
        //this.id = id; quem gera o id é o supabase
        if (usuario == null){
            throw new IllegalArgumentException("Usuario estar vazio");
        }
        else{
            this.usuario = usuario;
        }
        
        if ( acao == null ){
            throw new IllegalArgumentException("Ação estar vazio");
        }
        else {
            this.acao = acao;
        }
        this.dataHora = LocalDateTime.now(); // pega o dia e o horario da ação 
        this.descricao = usuario.getNome() + " realizou ação " + acao; // aqui gera a descrição da ação

    }

    // IMPORTANTE A auditoria não existe setters para não perder a credibilidade 
    public int getId (){
        return id; 
    }
    public Usuario getUsuario (){
        return usuario;
    }
    public TipoAcaoAuditoria getAcao (){
        return acao;
    }
    public LocalDateTime getDataHora (){
        return dataHora;
    }
    public String getDescricao (){
        return descricao;
    }
}

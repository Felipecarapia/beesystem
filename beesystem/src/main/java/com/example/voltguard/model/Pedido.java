package com.example.voltguard.model;

import java.time.LocalDateTime;

import com.example.voltguard.enums.StatusPedido;


public class Pedido {
    private int id;
    private Usuario vendedor; // o vendedor é um usuario por isso que o tipo dele é usuario 
    private StatusPedido status;
    private String justificativaRejeicao;
    private LocalDateTime dataCriacao;

    public Pedido (int id, Usuario vendedor){
          if (id > 0 ){
        this.id = id;
        } else {
            throw new IllegalArgumentException("Id não pode ser vazio");
        }
        if (vendedor == null){
             throw new IllegalArgumentException("Vendedor não pode ser vazio");
        }
        else {
            this.vendedor = vendedor;
        }
        this.status = StatusPedido.PENDENTE; // o pedido ele deve começar sempre em PENDENTE por isso não tem no construtor e ja começa como pendente 
        this.justificativaRejeicao = null; // a justificativa começa vazia ja que o pedido ainda não foi rejeitado 
        this.dataCriacao = LocalDateTime.now(); // aqui peda a data e o horario que o pedido foi criado 
    }

    public int getId (){
        return id;
    }
    public Usuario getVendedor (){
        return vendedor;
    }
    public LocalDateTime getDataCriacao (){
        return dataCriacao;
    }

    // so pode aprovar pedidos pensentes 
    public void aprovar (){
        if (status == StatusPedido.PENDENTE){
            this.status = StatusPedido.APROVADO; 
        }else if (status == StatusPedido.APROVADO) {
             throw new IllegalArgumentException("Pedido ja aprovado");
        }
        else{
            throw new IllegalArgumentException("Pedido rejeitado");
        }
    }
    //Para o pedido ser rejeitado ele precisa de uma justificativa então por isso é necessario essa validação e usa o mesmo criterio do aprvovado para validação 
    public void reprovar (String justificativaRejeicao){
        if (status == StatusPedido.PENDENTE){
            if (justificativaRejeicao == null || justificativaRejeicao.isBlank()){
                throw new IllegalArgumentException("Sua justificativa não pode ser vazio");
             }
             else {
            this.justificativaRejeicao = justificativaRejeicao;
            this.status = StatusPedido.REJEITADO;
        }
        }
        else if (status == StatusPedido.APROVADO) {
             throw new IllegalArgumentException("Pedido ja aprovado");
        }
        else{
            throw new IllegalArgumentException("Pedido rejeitado");
        }

    }

    //sobreescrevi porque quando o gerente lista os serviços ele enxergaria o diretório com o toString para retornar um representação textual 
    @Override
    public String toString (){
        return "Pedido{" +"id=" + id + ", vendedor=" + vendedor.getNome() + ", status=" + status + ", dataCriacao=" + dataCriacao + '}';
    }


}

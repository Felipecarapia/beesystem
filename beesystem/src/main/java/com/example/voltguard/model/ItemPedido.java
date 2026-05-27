package com.example.voltguard.model;

public class ItemPedido {
    //essa class foi criada para o gerente poder editar, remover, adicionar, excluir os itens
    private Material material;
    private int quantidade;

    public ItemPedido (Material material, int quantidade){
        if (material == null){
            throw new IllegalArgumentException("O nome do material não pode ser vazio");
        }
        else {
            this.material = material;
        }
        if (quantidade > 0){
            this.quantidade = quantidade;
        }
        else {
            throw new IllegalArgumentException("A quantidade deve sem maior que zero");
        }
    }
}

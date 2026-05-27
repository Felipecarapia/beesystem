package com.example.voltguard.service;

import com.example.voltguard.enums.PerfilUsuario;

import com.example.voltguard.model.Pedido;
import com.example.voltguard.model.Usuario;

public class GerenteService {
    // antes de começar tomos que garantir que quem estar usando é realmente um gerente 
    public void verificarGerente (Usuario usuario){
        if (usuario.getPerfil() != PerfilUsuario.GERENTE){
            throw new IllegalArgumentException("Acesso negado. Apenas gerentes podem acessar essa função");
        }     
    }
     public void aprovar(Usuario usuario, Pedido pedido){ //requisito RF08
        verificarGerente(usuario); // continua sempre chamando o metodo de verificar para garantir que apenas o gerente aprove ou reprove 
         if (pedido == null) {
        throw new IllegalArgumentException("Pedido não pode ser vazio");
    }
        pedido.aprovar();
    }
    public void reprovar(Usuario usuario, Pedido pedido, String justificativaRejeicao ){//requisito RF08
        verificarGerente(usuario);
         if (pedido == null) {
        throw new IllegalArgumentException("Pedido não pode ser vazio");
    }
        pedido.reprovar(justificativaRejeicao);
    }
    public void excluirPedido(Usuario usuario, Pedido pedido) { // requisito RF09
    verificarGerente(usuario);

    if (pedido == null) {
        throw new IllegalArgumentException("Pedido não pode ser vazio");
    }

    // Aqui futuramente o Repository vai excluir no banco
    }
    public void editarPedido(Usuario usuario, Pedido pedido) { // requisito RF09
    verificarGerente(usuario);

    if (pedido == null) {
        throw new IllegalArgumentException("Pedido não pode ser vazio");
    }
    // Aqui futuramente o Repository vai atualizar no banco
    }
    public void listarTodosPedidos (Usuario usuario){//requisito do RF07
        verificarGerente(usuario);
        // Futuramente: PedidoRepository vai buscar todos os pedidos no Supabase

    }
   
}

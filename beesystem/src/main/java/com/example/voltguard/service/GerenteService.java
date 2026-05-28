package com.example.voltguard.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.enums.PerfilUsuario;
import com.example.voltguard.enums.TipoAcaoAuditoria;
import com.example.voltguard.exception.ResourceNotFoundException;
import com.example.voltguard.model.ItemPedido;
import com.example.voltguard.model.Pedido;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.repository.PedidoRepository;

@Service
public class GerenteService {

    private final PedidoRepository pedidoRepository;
    private final AuditoriaService auditoriaService;

    public GerenteService(PedidoRepository pedidoRepository, AuditoriaService auditoriaService) {
        this.pedidoRepository = pedidoRepository;
        this.auditoriaService = auditoriaService;
    }

    public void verificarGerente(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário vazio");
        }
        if (usuario.getPerfil() != PerfilUsuario.GERENTE) {
            throw new IllegalArgumentException("Acesso negado. Apenas gerentes podem acessar essa função");
        }
    }

    @Transactional
    public Pedido aprovar(Usuario usuario, Integer pedidoId) {
        verificarGerente(usuario);
        Pedido pedido = buscarPedidoPorId(pedidoId);
        pedido.aprovar();
        Pedido salvo = pedidoRepository.save(pedido);
        auditoriaService.registrarAuditoria(usuario, TipoAcaoAuditoria.APROVACAO_PEDIDO);
        return salvo;
    }

    @Transactional
    public Pedido reprovar(Usuario usuario, Integer pedidoId, String justificativaRejeicao) {
        verificarGerente(usuario);
        Pedido pedido = buscarPedidoPorId(pedidoId);
        pedido.reprovar(justificativaRejeicao);
        Pedido salvo = pedidoRepository.save(pedido);
        auditoriaService.registrarAuditoria(usuario, TipoAcaoAuditoria.REJEICAO_PEDIDO);
        return salvo;
    }

    @Transactional
    public void excluirPedido(Usuario usuario, Integer pedidoId) {
        verificarGerente(usuario);
        Pedido pedido = buscarPedidoPorId(pedidoId);
        pedidoRepository.delete(pedido);
        auditoriaService.registrarAuditoria(usuario, TipoAcaoAuditoria.EXCLUSAO_PEDIDO);
    }

    @Transactional
    public Pedido editarPedido(Usuario usuario, Integer pedidoId, List<ItemPedido> itens) {
        verificarGerente(usuario);
        Pedido pedido = buscarPedidoPorId(pedidoId);
        pedido.setItens(itens);
        Pedido salvo = pedidoRepository.save(pedido);
        auditoriaService.registrarAuditoria(usuario, TipoAcaoAuditoria.EDICAO_PEDIDO);
        return salvo;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarTodosPedidos(Usuario usuario) {
        verificarGerente(usuario);
        return pedidoRepository.findAllByOrderByDataCriacaoDesc();
    }

    private Pedido buscarPedidoPorId(Integer pedidoId) {
        if (pedidoId == null || pedidoId <= 0) {
            throw new IllegalArgumentException("Pedido não pode ser vazio");
        }
        return pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));
    }
}

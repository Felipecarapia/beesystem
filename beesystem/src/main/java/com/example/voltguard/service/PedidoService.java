package com.example.voltguard.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.exception.ResourceNotFoundException;
import com.example.voltguard.model.Pedido;
import com.example.voltguard.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAllByOrderByDataCriacaoDesc();
    }

    @Transactional(readOnly = true)
    public Pedido buscarPorId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id não pode ser vazio");
        }
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPorVendedor(Integer vendedorId) {
        if (vendedorId == null || vendedorId <= 0) {
            throw new IllegalArgumentException("Id do vendedor não pode ser vazio");
        }
        return pedidoRepository.findByVendedorIdOrderByDataCriacaoDesc(vendedorId);
    }

    @Transactional
    public Pedido salvar(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não pode ser vazio");
        }
        return pedidoRepository.save(pedido);
    }

    @Transactional
    public void excluir(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não pode ser vazio");
        }
        pedidoRepository.delete(pedido);
    }
}

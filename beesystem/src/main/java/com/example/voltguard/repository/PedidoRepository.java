package com.example.voltguard.repository;

import com.example.voltguard.model.Pedido;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    @Override
    @EntityGraph(attributePaths = {"vendedor", "itens", "itens.material"})
    List<Pedido> findAll();

    @Override
    @EntityGraph(attributePaths = {"vendedor", "itens", "itens.material"})
    Optional<Pedido> findById(Integer id);

    @EntityGraph(attributePaths = {"vendedor", "itens", "itens.material"})
    List<Pedido> findByVendedorIdOrderByDataCriacaoDesc(Integer vendedorId);

    @EntityGraph(attributePaths = {"vendedor", "itens", "itens.material"})
    List<Pedido> findAllByOrderByDataCriacaoDesc();
}

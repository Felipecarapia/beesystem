package com.example.voltguard.controller;

import com.example.voltguard.dto.ItemPedidoRequestDto;
import com.example.voltguard.dto.ItemPedidoResponseDto;
import com.example.voltguard.dto.PedidoResponseDto;
import com.example.voltguard.dto.PedidoUpdateRequestDto;
import com.example.voltguard.dto.RejeitarPedidoRequestDto;
import com.example.voltguard.dto.UsuarioResponseDto;
import com.example.voltguard.model.ItemPedido;
import com.example.voltguard.model.Material;
import com.example.voltguard.model.Pedido;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.service.GerenteService;
import com.example.voltguard.service.MaterialService;
import com.example.voltguard.service.PedidoService;
import com.example.voltguard.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gerentes/{gerenteId}/pedidos")
public class GerenteController {

    private final GerenteService gerenteService;
    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;
    private final MaterialService materialService;

    public GerenteController(GerenteService gerenteService, PedidoService pedidoService, UsuarioService usuarioService, MaterialService materialService) {
        this.gerenteService = gerenteService;
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
        this.materialService = materialService;
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDto>> listarTodos(@PathVariable("gerenteId") Integer gerenteId) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        return ResponseEntity.ok(
                gerenteService.listarTodosPedidos(gerente).stream()
                        .map(this::toResponseDto)
                        .toList());
    }

    @PutMapping("/{pedidoId}/aprovar")
    public ResponseEntity<PedidoResponseDto> aprovar(@PathVariable("gerenteId") Integer gerenteId, @PathVariable("pedidoId") Integer pedidoId) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        Pedido pedido = gerenteService.aprovar(gerente, pedidoId);
        return ResponseEntity.ok(toResponseDto(pedidoService.buscarPorId(pedido.getId())));
    }

    @PutMapping("/{pedidoId}/rejeitar")
    public ResponseEntity<PedidoResponseDto> rejeitar(
            @PathVariable("gerenteId") Integer gerenteId,
            @PathVariable("pedidoId") Integer pedidoId,
            @Valid @RequestBody RejeitarPedidoRequestDto request) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        Pedido pedido = gerenteService.reprovar(gerente, pedidoId, request.justificativaRejeicao());
        return ResponseEntity.ok(toResponseDto(pedidoService.buscarPorId(pedido.getId())));
    }

    @PutMapping("/{pedidoId}")
    public ResponseEntity<PedidoResponseDto> editar(
            @PathVariable("gerenteId") Integer gerenteId,
            @PathVariable("pedidoId") Integer pedidoId,
            @Valid @RequestBody PedidoUpdateRequestDto request) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        Pedido pedido = gerenteService.editarPedido(gerente, pedidoId, mapearItens(request.itens()));
        return ResponseEntity.ok(toResponseDto(pedidoService.buscarPorId(pedido.getId())));
    }

    @DeleteMapping("/{pedidoId}")
    public ResponseEntity<Void> excluir(@PathVariable("gerenteId") Integer gerenteId, @PathVariable("pedidoId") Integer pedidoId) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        gerenteService.excluirPedido(gerente, pedidoId);
        return ResponseEntity.noContent().build();
    }

    private List<ItemPedido> mapearItens(List<ItemPedidoRequestDto> itens) {
        return itens.stream()
                .map(item -> {
                    Material material = materialService.buscarPorId(item.materialId());
                    return new ItemPedido(material, item.quantidade());
                })
                .toList();
    }

    private PedidoResponseDto toResponseDto(Pedido pedido) {
        return new PedidoResponseDto(
                pedido.getId(),
                toUsuarioResponseDto(pedido.getVendedor()),
                pedido.getStatus(),
                pedido.getJustificativaRejeicao(),
                pedido.getDataCriacao(),
                pedido.getItens().stream()
                        .map(this::toItemPedidoResponseDto)
                        .toList());
    }

    private ItemPedidoResponseDto toItemPedidoResponseDto(ItemPedido itemPedido) {
        Material material = itemPedido.getMaterial();
        return new ItemPedidoResponseDto(
                itemPedido.getId(),
                new com.example.voltguard.dto.MaterialResponseDto(
                        material.getId(),
                        material.getNome(),
                        material.getFornecedor(),
                        material.getDataValidade(),
                        material.estaVencido()),
                itemPedido.getQuantidade());
    }

    private UsuarioResponseDto toUsuarioResponseDto(Usuario usuario) {
        return new UsuarioResponseDto(
                usuario.getId(),
                usuario.getNome(),
                usuario.getCpf(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.isAtivo());
    }
}

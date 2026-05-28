package com.example.voltguard.controller;

import com.example.voltguard.dto.ItemPedidoRequestDto;
import com.example.voltguard.dto.ItemPedidoResponseDto;
import com.example.voltguard.dto.PedidoCreateRequestDto;
import com.example.voltguard.dto.PedidoResponseDto;
import com.example.voltguard.dto.UsuarioResponseDto;
import com.example.voltguard.model.ItemPedido;
import com.example.voltguard.model.Material;
import com.example.voltguard.model.Pedido;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.service.MaterialService;
import com.example.voltguard.service.PedidoService;
import com.example.voltguard.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;
    private final MaterialService materialService;

    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService, MaterialService materialService) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
        this.materialService = materialService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> criar(@Valid @RequestBody PedidoCreateRequestDto request) {
        Usuario vendedor = usuarioService.buscarPorId(request.vendedorId());
        Pedido pedido = new Pedido(vendedor);
        pedido.setItens(mapearItens(request.itens()));
        Pedido salvo = pedidoService.salvar(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDto(salvo));
    }

    @GetMapping("/{pedidoId}")
    public ResponseEntity<PedidoResponseDto> buscarPorId(@PathVariable("pedidoId") Integer pedidoId) {
        return ResponseEntity.ok(toResponseDto(pedidoService.buscarPorId(pedidoId)));
    }

    @GetMapping("/vendedor/{vendedorId}")
    public ResponseEntity<List<PedidoResponseDto>> listarPorVendedor(@PathVariable("vendedorId") Integer vendedorId) {
        return ResponseEntity.ok(
                pedidoService.listarPorVendedor(vendedorId).stream()
                        .map(this::toResponseDto)
                        .toList());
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

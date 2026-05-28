package com.example.voltguard.dto;

import com.example.voltguard.enums.StatusPedido;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDto(
        Integer id,
        UsuarioResponseDto vendedor,
        StatusPedido status,
        String justificativaRejeicao,
        LocalDateTime dataCriacao,
        List<ItemPedidoResponseDto> itens) {
}

package com.example.voltguard.dto;

public record ItemPedidoResponseDto(
        Integer id,
        MaterialResponseDto material,
        int quantidade) {
}

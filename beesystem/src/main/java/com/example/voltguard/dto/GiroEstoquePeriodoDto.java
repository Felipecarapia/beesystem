package com.example.voltguard.dto;

public record GiroEstoquePeriodoDto(
        String periodo,
        long quantidadeItens,
        long quantidadePedidos) {
}

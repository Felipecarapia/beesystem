package com.example.voltguard.dto;

public record GiroEstoqueMaterialDto(
        Integer materialId,
        String nome,
        String fornecedor,
        long quantidadeItens) {
}

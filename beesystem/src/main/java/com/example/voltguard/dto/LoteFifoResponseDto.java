package com.example.voltguard.dto;

import java.time.LocalDate;

public record LoteFifoResponseDto(
        Integer materialId,
        String nome,
        String fornecedor,
        LocalDate dataValidade,
        boolean vencido,
        long diasRestantes) {
}

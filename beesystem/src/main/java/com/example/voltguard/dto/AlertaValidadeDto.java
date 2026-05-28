package com.example.voltguard.dto;

import java.time.LocalDate;

public record AlertaValidadeDto(
        Integer materialId,
        String nome,
        String fornecedor,
        LocalDate dataValidade,
        long diasRestantes,
        String status) {
}

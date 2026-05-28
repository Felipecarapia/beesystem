package com.example.voltguard.dto;

import java.time.LocalDate;

public record MaterialResponseDto(
        Integer id,
        String nome,
        String fornecedor,
        LocalDate dataValidade,
        boolean vencido) {
}

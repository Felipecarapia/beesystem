package com.example.voltguard.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record MaterialRequestDto(
        @NotBlank String nome,
        String fornecedor,
        @NotNull LocalDate dataValidade) {
}

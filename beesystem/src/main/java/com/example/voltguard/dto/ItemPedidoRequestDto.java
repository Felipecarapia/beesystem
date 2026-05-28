package com.example.voltguard.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemPedidoRequestDto(
        @NotNull Integer materialId,
        @Min(1) int quantidade) {
}

package com.example.voltguard.dto;

import jakarta.validation.constraints.NotBlank;

public record RejeitarPedidoRequestDto(
        @NotBlank String justificativaRejeicao) {
}

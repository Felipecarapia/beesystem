package com.example.voltguard.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record PedidoUpdateRequestDto(
        @NotEmpty @Valid List<ItemPedidoRequestDto> itens) {
}

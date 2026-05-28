package com.example.voltguard.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PedidoCreateRequestDto(
        @NotNull Integer vendedorId,
        @NotEmpty @Valid List<ItemPedidoRequestDto> itens) {
}

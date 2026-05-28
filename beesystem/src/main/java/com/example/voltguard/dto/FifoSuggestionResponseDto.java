package com.example.voltguard.dto;

import java.util.List;

public record FifoSuggestionResponseDto(
        LoteFifoResponseDto loteSugerido,
        List<LoteFifoResponseDto> lotesOrdenados) {
}
